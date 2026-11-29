import type { Product, ProductSource } from "./types.js";

const API_URL = "https://fakestoreapi.com";

export class FakeStoreProductSource implements ProductSource {
  private cachedProducts: Product[] | null = null;
  private cacheExpiresAt = 0;

  async list(): Promise<Product[]> {
    if (this.cachedProducts && Date.now() < this.cacheExpiresAt) return this.cachedProducts;
    const response = await fetch(`${API_URL}/products`, { signal: AbortSignal.timeout(8_000) });
    if (!response.ok) throw new Error(`Product source returned ${response.status}`);

    const payload: unknown = await response.json();
    if (!Array.isArray(payload)) throw new Error("Product source returned an invalid catalogue");
    this.cachedProducts = payload as Product[];
    this.cacheExpiresAt = Date.now() + 60_000;
    return this.cachedProducts;
  }
}

export function topRated(products: Product[], limit = 5): Product[] {
  return [...products]
    .sort((a, b) => b.rating.rate - a.rating.rate || b.rating.count - a.rating.count)
    .slice(0, limit);
}

export function searchProducts(products: Product[], query: string): Product[] {
  const term = query.trim().toLocaleLowerCase();
  if (!term) return [];
  return products.filter((product) =>
    `${product.title} ${product.description} ${product.category}`.toLocaleLowerCase().includes(term),
  );
}

export function productsForCategory(products: Product[], category: string): Product[] {
  return products.filter((product) => product.category === category);
}
