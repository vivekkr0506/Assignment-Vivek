# Market / Place

A small product catalogue proof of concept built for the AI-Native Engineer challenge. The Android client uses Kotlin and Jetpack Compose. A TypeScript API owns all product-source access and sends enquiry emails through a locally runnable SMTP sink.

## Project layout

- `app/` — Android application (Compose UI, MVVM, Hilt, Retrofit).
- `backend/` — TypeScript / Fastify API, product-source adapter, enquiry validation and SMTP adapter.
- `docker-compose.yml` — API and Mailpit for local development.
- `DECISIONS.md` — assumptions, trade-offs and next steps.
- `AI_USAGE.md` — tools, prompts, review notes and actual time spent.
- `backend/src/*.test.ts` — focused API and catalogue unit tests.

## Run the backend and local email inbox

Requirements: Node.js 22+, npm, and Docker Compose.

```sh
docker compose up --build
```

The API listens on `http://localhost:3000`; Mailpit's inbox is at `http://localhost:8025`. The API fetches catalogue data from Fake Store API at request time. Enquiries are validated by the API and delivered to `sales@example.test` through Mailpit. No paid email account is needed for the demo.

For development without Docker, run Mailpit locally, then:

```sh
cd backend
npm install
npm run dev
```

Copy `.env.example` to `.env` and adjust SMTP settings only when using a different local SMTP server. Do not commit `.env` or real credentials.

## Run the Android app

Start the API first, then open this project in Android Studio and run the `app` configuration on an Android Emulator. The default API base URL is `http://10.0.2.2:3000`, the Android Emulator's host-machine alias.

For a physical Android device, set `catalogueApiBaseUrl` to the host computer's LAN address and ensure the phone can reach that address, for example:

```sh
./gradlew installDebug -PcatalogueApiBaseUrl=http://192.168.1.20:3000
```

Replace the sample IP with the host's address on the same network. The local build permits cleartext HTTP to make this local-only setup work; use HTTPS for a deployed environment.

## Acceptance criteria covered

- **Home:** displays the five highest-rated products (rating descending, review count breaks ties).
- **Categories:** lists available categories. A category screen shows its top-rated products followed by the remaining products.
- **Search:** case-insensitive substring search across product title, description, and category; a blank query is rejected.
- **Product details:** opens a product detail view with image, description, price, category, and rating.
- **Enquiry:** validates name and email on both client and server, sends the message to the configured sales inbox, and shows a thank-you state only after successful delivery.
- **Backend boundary:** the Android app calls only the Node API. The API is the only component that calls Fake Store API.
- **Image boundary:** the Android app requests image bytes through the Node API's product-image route, which validates and proxies Fake Store image URLs.

## Run backend checks

```sh
cd backend
npm install
npm test
npm run build
```

The tests cover catalogue sorting/search/category selection and the API's featured, category and enquiry flows. For this challenge, the reviewer should also build and run the app on an Android Emulator against the local API.

## Verification completed in this environment

- `./gradlew :app:assembleDebug` — passed.
- `cd backend && npm test` — 6 tests passed.
- `cd backend && npm run build` — passed.
- `cd backend && npm audit` — 0 vulnerabilities.

An Android Emulator and Docker were unavailable here, so the live UI/network/email flow was not run. The README contains the local run steps for a reviewer with those tools.

## Submission items

The source, tests, README, decisions, AI usage notes and time-spent record are included in this submission. The implementation is provided on `feature/ai-native-catalogue` for review into `main`; see `PULL_REQUEST.md` for the change summary. Do not commit `.env` files or real credentials.
