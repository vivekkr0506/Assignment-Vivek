import Fastify from "fastify";
import cors from "@fastify/cors";
import { z } from "zod";
import { FakeStoreProductSource, productsForCategory, searchProducts, topRated } from "./catalogue.js";
import { SmtpEnquirySender } from "./email.js";
import type { ProductSource, EnquirySender } from "./types.js";

const enquirySchema = z.object({
  productId: z.number().int().positive(),
  name: z.string().trim().min(2).max(100),
  email: z.string().trim().email().max(254),
  phone: z.string().trim().max(40).optional().or(z.literal("")),
  message: z.string().trim().max(1_000).optional().or(z.literal("")),
});

export function createServer(
  source: ProductSource = new FakeStoreProductSource(),
  sender: EnquirySender = new SmtpEnquirySender(),
) {
  const app = Fastify({ logger: process.env.NODE_ENV !== "test" });
  app.register(cors, { origin: true });

  app.get("/health", async () => ({ status: "ok" }));

  app.get("/api/products/featured", async (_request, reply) => {
    try {
      return topRated(await source.list());
    } catch (error) {
      app.log.error(error, "Unable to load featured products");
      return reply.code(502).send({ error: "PRODUCT_SOURCE_UNAVAILABLE", message: "Products are temporarily unavailable." });
    }
  });

  app.get("/api/products", async (_request, reply) => {
    try {
      return await source.list();
    } catch (error) {
      app.log.error(error, "Unable to load products");
      return reply.code(502).send({ error: "PRODUCT_SOURCE_UNAVAILABLE", message: "Products are temporarily unavailable." });
    }
  });

  app.get<{ Querystring: { q?: string } }>("/api/products/search", async (request, reply) => {
    const query = (request.query.q ?? "").trim();
    if (!query) return reply.code(400).send({ error: "QUERY_REQUIRED", message: "Enter a search term." });
    try {
      return searchProducts(await source.list(), query);
    } catch (error) {
      app.log.error(error, "Unable to search products");
      return reply.code(502).send({ error: "PRODUCT_SOURCE_UNAVAILABLE", message: "Products are temporarily unavailable." });
    }
  });

  app.get<{ Params: { id: string } }>("/api/products/:id", async (request, reply) => {
    const id = Number(request.params.id);
    if (!Number.isInteger(id) || id < 1) return reply.code(400).send({ error: "INVALID_PRODUCT_ID" });
    try {
      const product = (await source.list()).find((item) => item.id === id);
      return product ?? reply.code(404).send({ error: "PRODUCT_NOT_FOUND" });
    } catch (error) {
      app.log.error(error, "Unable to load product");
      return reply.code(502).send({ error: "PRODUCT_SOURCE_UNAVAILABLE", message: "Products are temporarily unavailable." });
    }
  });

  app.get<{ Params: { id: string } }>("/api/products/:id/image", async (request, reply) => {
    const id = Number(request.params.id);
    if (!Number.isInteger(id) || id < 1) return reply.code(400).send({ error: "INVALID_PRODUCT_ID" });
    try {
      const product = (await source.list()).find((item) => item.id === id);
      if (!product) return reply.code(404).send({ error: "PRODUCT_NOT_FOUND" });
      const imageUrl = new URL(product.image);
      if (imageUrl.protocol !== "https:" || imageUrl.hostname !== "fakestoreapi.com") {
        return reply.code(502).send({ error: "INVALID_PRODUCT_IMAGE" });
      }
      const response = await fetch(imageUrl, { signal: AbortSignal.timeout(8_000) });
      if (!response.ok) return reply.code(502).send({ error: "PRODUCT_IMAGE_UNAVAILABLE" });
      const image = Buffer.from(await response.arrayBuffer());
      return reply
        .type(response.headers.get("content-type") ?? "application/octet-stream")
        .header("cache-control", "public, max-age=3600")
        .send(image);
    } catch (error) {
      app.log.error(error, "Unable to load product image");
      return reply.code(502).send({ error: "PRODUCT_IMAGE_UNAVAILABLE" });
    }
  });

  app.get<{ Params: { category: string } }>("/api/categories/:category/products", async (request, reply) => {
    try {
      const all = await source.list();
      const items = productsForCategory(all, request.params.category);
      if (items.length === 0) return reply.code(404).send({ error: "CATEGORY_NOT_FOUND" });
      return { featured: topRated(items), products: items };
    } catch (error) {
      app.log.error(error, "Unable to load category");
      return reply.code(502).send({ error: "PRODUCT_SOURCE_UNAVAILABLE", message: "Products are temporarily unavailable." });
    }
  });

  app.post("/api/enquiries", async (request, reply) => {
    const parsed = enquirySchema.safeParse(request.body);
    if (!parsed.success) {
      return reply.code(400).send({ error: "INVALID_ENQUIRY", fields: parsed.error.flatten().fieldErrors });
    }
    try {
      const product = (await source.list()).find((item) => item.id === parsed.data.productId);
      if (!product) return reply.code(404).send({ error: "PRODUCT_NOT_FOUND" });
      await sender.send(parsed.data, product);
      return reply.code(202).send({ status: "accepted", message: "Thank you. Your enquiry has been sent." });
    } catch (error) {
      app.log.error(error, "Unable to send enquiry");
      return reply.code(503).send({ error: "ENQUIRY_DELIVERY_FAILED", message: "We could not send your enquiry. Please try again." });
    }
  });

  return app;
}
