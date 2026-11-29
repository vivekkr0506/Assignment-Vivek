# Decisions and assumptions

## Acceptance criteria assumptions

- “Top rated” means descending rating score. Review count is the tie-breaker. The home page shows at most five products.
- The category view keeps top-rated products in a featured section and shows every remaining item below it, without duplicating the featured products.
- Search is a case-insensitive substring match over title, description and category. This makes “text matching” useful with the fields provided by Fake Store API.
- Product details are fetched by product ID through the backend, even when the product is already present in a list. This keeps the API boundary consistent.
- An enquiry needs a name of at least two characters and a valid email. Phone and message are optional. The app confirms success only after the mail adapter accepts the message.
- The reviewer can inspect the outgoing email in Mailpit at `localhost:8025`. The sales recipient defaults to `sales@example.test`; replace SMTP host, port and recipient settings for a real deployment.

## Design choices

- **Android: Compose + MVVM.** Composables render state and emit user events. `CatalogueViewModel` owns screen state and lifecycle-scoped coroutines. This keeps network work out of the UI and retains state across configuration changes.
- **Hilt.** Dependencies are assembled in one network module and injected into the ViewModel through the repository interface. Tests or a later product source can replace the implementation without changing the screens.
- **Retrofit.** The API interface describes the typed client/server contract, query parameters, paths and request body in one place. Retrofit's suspend calls make network work main-safe without custom thread handling.
- **Node.js + TypeScript + Fastify.** This keeps the server small while using types at API boundaries. Zod validates incoming enquiry data.
- **Adapters for product source and email.** Fake Store API and SMTP are implementation details behind interfaces. They can be replaced independently as the product evolves.
- **Product images go through the API.** The Android app requests an image by product ID; the backend validates the source host and proxies the image. This keeps the client from making direct Fake Store requests for catalogue data or images.
- **Short in-memory catalogue cache.** The API caches the product list for one minute so image proxy requests and nearby screens do not each refetch the full catalogue. The cache is intentionally process-local for the PoC.
- **Mailpit for the local demo.** The challenge forbids dependencies on paid services/accounts the reviewer must create. Mailpit gives the reviewer a real SMTP-delivery path with a local inbox and no account.
- **No database.** Product data is external and enquiry submission is an email workflow. Persisting enquiries would add setup and state the brief does not ask for. A durable queue/database is a sensible next step if delivery guarantees become a product requirement.

## Simplifications and next work

- Email delivery is synchronous in this proof of concept. A production system should persist enquiries, send asynchronously, retry transient delivery failures and expose a traceable enquiry ID.
- The local Android configuration uses HTTP to reach the host API from an emulator. A deployed build should use HTTPS and a build-type-specific server URL.
- The critical-path Android ViewModel and Compose tests are included. Before shipping beyond the PoC, expand coverage for form validation, accessibility, retry/backoff policy and image caching.
- Add pagination and server-side caching if the product catalogue grows.
