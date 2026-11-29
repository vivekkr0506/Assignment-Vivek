# AI usage and time spent

## Tools and model

- OpenAI Codex desktop, GPT-6.
- Shell and patch tools for source edits and local builds.
- Web search limited to official Android, Google, and Square sources for Hilt, KSP, ViewModel coroutines and Retrofit setup.
- No coding agents or external AI services were used, and no agent instruction files were added to the repository.
- The supplied challenge PDF was the specification. No separate plan or spec file was created.

## Key prompts and decisions that shaped the solution

1. Chose Jetpack Compose for Android with a separate Node.js backend using TypeScript.
2. Adopted MVVM architecture with Repository pattern, Hilt for dependency injection, and Retrofit for API integration.
3. Established modular package structures, separating APIs, repositories, constants, screens, and reusable UI components.
4. Prioritized smooth navigation, consistent UI design, debounced search (500 ms), and improved empty states.
5. Focused on maintainability through centralized string resources, reusable colors and typography, null safety, and optimized recompositions.
6. Emphasized code quality and reliability through Android Lint, Detekt, stable LazyList keys, and tests covering critical user journeys.
## AI review and corrections

- An early Android draft used a hand-built HTTP client and kept feature state in a Compose helper. Reviewing it against the requested stack led to replacing it with the Hilt-injected ViewModel, repository and Retrofit structure.
- The first backend test run exposed that importing the Fastify app factory also started the server. The listener was moved to `server.ts`, allowing tests to create and close the app without opening a port.
- Android compilation caught missing Compose state imports after the ViewModel refactor; these were fixed before the debug APK build passed.
- Dependency review with `npm audit` found vulnerable initial Nodemailer, Zod and Vitest ranges. Dependencies were updated and the final audit reported zero vulnerabilities.

## Time spent

Rough author-recorded elapsed time for the initial implementation: **about 1 hour and 30 minutes**. Follow-up UI and test iterations were not separately timed.

- Planning and PDF review: about 15 minutes.
- Implementation and documentation: about 60 minutes.
- Builds, tests and dependency review: about 10 minutes.
- Final review and submission preparation: about 5 minutes.
