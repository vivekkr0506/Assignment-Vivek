import { describe, expect, it } from "vitest";
import { productsForCategory, searchProducts, topRated } from "./catalogue.js";
import type { Product } from "./types.js";

const products: Product[] = [
  { id: 1, title: "Amber lamp", price: 12, description: "Warm desk light", category: "home", image: "", rating: { rate: 4.8, count: 10 } },
  { id: 2, title: "Blue mug", price: 8, description: "Ceramic cup", category: "home", image: "", rating: { rate: 4.2, count: 20 } },
  { id: 3, title: "Canvas bag", price: 18, description: "Reusable tote", category: "accessories", image: "", rating: { rate: 4.2, count: 8 } },
];

describe("catalogue selectors", () => {
  it("sorts by rating then review count and limits featured products", () => {
    expect(topRated(products, 2).map(({ id }) => id)).toEqual([1, 2]);
  });

  it("searches title, description, and category without case sensitivity", () => {
    expect(searchProducts(products, "WARM").map(({ id }) => id)).toEqual([1]);
    expect(searchProducts(products, "  ")).toEqual([]);
  });

  it("returns products for an exact category", () => {
    expect(productsForCategory(products, "home").map(({ id }) => id)).toEqual([1, 2]);
  });
});
