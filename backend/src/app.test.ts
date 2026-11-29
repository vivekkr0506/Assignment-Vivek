import { describe, expect, it } from "vitest";
import { createServer } from "./app.js";
import type { EnquirySender, Product, ProductSource } from "./types.js";

const sample: Product[] = [
  { id: 1, title: "Desk lamp", price: 18, description: "A warm reading light", category: "home & living", image: "https://example.test/lamp.png", rating: { rate: 4.9, count: 12 } },
  { id: 2, title: "Ceramic cup", price: 9, description: "Hand finished", category: "home & living", image: "https://example.test/cup.png", rating: { rate: 4.2, count: 18 } },
  { id: 3, title: "Canvas tote", price: 14, description: "Everyday bag", category: "accessories", image: "https://example.test/tote.png", rating: { rate: 4.5, count: 9 } },
];

class StubSource implements ProductSource {
  async list() { return sample; }
}

class StubSender implements EnquirySender {
  sent: unknown[] = [];
  async send(enquiry: unknown, product: unknown) { this.sent.push({ enquiry, product }); }
}

describe("catalogue API", () => {
  it("returns five-or-fewer top-rated products on the featured route", async () => {
    const app = createServer(new StubSource(), new StubSender());
    const response = await app.inject({ method: "GET", url: "/api/products/featured" });
    expect(response.statusCode).toBe(200);
    expect(response.json().map((product: Product) => product.id)).toEqual([1, 3, 2]);
    await app.close();
  });

  it("returns the selected category with featured items separated from the rest", async () => {
    const app = createServer(new StubSource(), new StubSender());
    const response = await app.inject({ method: "GET", url: "/api/categories/home%20%26%20living/products" });
    expect(response.statusCode).toBe(200);
    expect(response.json().featured.map((product: Product) => product.id)).toEqual([1, 2]);
    expect(response.json().products).toHaveLength(2);
    await app.close();
  });

  it("validates and hands a valid enquiry to the mail adapter", async () => {
    const sender = new StubSender();
    const app = createServer(new StubSource(), sender);
    const invalid = await app.inject({ method: "POST", url: "/api/enquiries", payload: { productId: 1, name: "A", email: "bad" } });
    expect(invalid.statusCode).toBe(400);

    const accepted = await app.inject({
      method: "POST",
      url: "/api/enquiries",
      payload: { productId: 1, name: "Alex Example", email: "alex@example.test", phone: "", message: "Please send details" },
    });
    expect(accepted.statusCode).toBe(202);
    expect(sender.sent).toHaveLength(1);
    await app.close();
  });
});
