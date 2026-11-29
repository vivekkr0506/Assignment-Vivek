# Market / Place

A small product catalogue proof of concept built for the AI-Native Engineer challenge. The Android client uses Kotlin and Jetpack Compose. A TypeScript API owns all product-source access and sends enquiry emails through a locally runnable SMTP sink.

## Technology choices

The challenge calls for a mobile client and allows an Android implementation, so Kotlin and Jetpack Compose provide a native Android app with declarative UI and lifecycle-aware state. Node.js with TypeScript and Fastify keeps the backend lightweight for catalogue I/O and email delivery, while TypeScript types and Zod validation make API boundaries easier to review. The API isolates the mobile app from the product source and SMTP provider, so either integration can be replaced without changing the Android UI.

## Project layout

- `app/` — Android application (Compose UI, MVVM, Hilt, Retrofit).
- `backend/` — TypeScript / Fastify API, product-source adapter, enquiry validation and SMTP adapter.
- `docker-compose.yml` — API and Mailpit for local development.
- `DECISIONS.md` — assumptions, trade-offs and next steps.
- `AI_USAGE.md` — tools, prompts, review notes and actual time spent.
- `backend/src/*.test.ts` — focused API and catalogue unit tests.

## Setup and run

### Requirements

- Android Studio with Android SDK 37 and a Java 17 Gradle JDK.
- Node.js 22+ and npm to run the API locally or run backend checks.
- Docker Desktop with Docker Compose is optional. It is the quickest way to run the API and local email inbox together.
- Internet access is required for the API to retrieve catalogue data and product images from Fake Store API.

### Start the API and local email inbox with Docker (recommended)

From the repository root:

```sh
docker compose up --build
```

This starts the API at `http://localhost:3000` and Mailpit at `http://localhost:8025`. Check the API at `http://localhost:3000/health`; it should return `{"status":"ok"}`. Enquiries are sent to the demo recipient `sales@example.test`, and can be inspected in the Mailpit inbox. No account or real email credentials are required. Stop the services with `Ctrl+C`; run `docker compose down` to remove the containers.

### Run the API without Docker

Docker is not required to run the API. Install Node.js 22+, install dependencies, and start the server:

```sh
cd backend
npm ci
npm run dev
```

The API listens on port `3000`. Verify it at `http://localhost:3000/health`. **Without Docker, the API and catalogue browsing still work, but enquiry email will not work unless you also run a reachable SMTP server.** The default SMTP host and port are `localhost:1025`. To test the full enquiry flow without Docker, install and run Mailpit locally on port `1025` in a second terminal. Mailpit's web inbox defaults to `http://localhost:8025`.

The backend reads these optional environment variables; the defaults are suitable for local Mailpit:

| Variable | Default | Purpose |
| --- | --- | --- |
| `PORT` | `3000` | API listening port |
| `SMTP_HOST` | `localhost` | SMTP server hostname |
| `SMTP_PORT` | `1025` | SMTP server port |
| `SALES_EMAIL` | `sales@example.test` | Enquiry recipient |
| `MAIL_FROM` | `catalogue@example.test` | Sender address |

Set these in the shell or IDE run configuration when using another SMTP provider. `backend/.env.example` lists the local defaults; the app reads process environment variables, so a `.env` file is not loaded automatically. Do not commit real credentials.

### Run the Android app

Start the API first. Open the repository in Android Studio and run the `app` configuration on an Android Emulator. The default API URL, `http://10.0.2.2:3000`, uses the Android Emulator's host-machine alias; no app configuration change is needed for the default emulator setup.

To build and install from the command line:

```sh
./gradlew installDebug
```

For a physical Android device, connect the device and computer to the same network, then set the API URL to the computer's LAN IP address:

```sh
./gradlew installDebug -PcatalogueApiBaseUrl=http://192.168.1.20:3000
```

Replace `192.168.1.20` with the computer's reachable LAN address. Allow inbound connections to port `3000` if the computer firewall blocks the device. The local build permits cleartext HTTP for development; use HTTPS for a deployed environment.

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
