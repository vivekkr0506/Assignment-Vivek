# Product catalogue proof of concept

## Summary

- Build a Jetpack Compose Android catalogue with top-rated products, categories, search, details and an enquiry flow.
- Add a TypeScript/Fastify API that owns Fake Store API access and validates enquiries.
- Deliver local SMTP to Mailpit so reviewers can inspect enquiry emails without a paid account.
- Document assumptions, trade-offs, AI usage and local setup.

## Review notes

- Start the API and local mail inbox with `docker compose up --build`.
- Run the Android app on an Android Emulator with the API running.
- Run backend checks with `cd backend && npm install && npm test && npm run build`.
- Review `DECISIONS.md` and `AI_USAGE.md` for assumptions and implementation notes.
