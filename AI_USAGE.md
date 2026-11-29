# AI usage and time spent

## Tools and model

- OpenAI Codex desktop, GPT-6.
- Shell and patch tools for source edits and local builds.
- Web search limited to official Android, Google, and Square sources for Hilt, KSP, ViewModel coroutines and Retrofit setup.
- No coding agents or external AI services were used.

## Prompts and decisions that shaped the solution

1. Build the challenge as a Jetpack Compose Android application with a separate Node.js/TypeScript backend.
2. Confirm the proposed stack and explain the design choices in interview-ready terms before making changes.
3. Follow the PDF's acceptance criteria and “What to submit” list.
4. Use MVVM, a repository, Hilt dependency injection and Retrofit in the Android app.

## Review notes

- The first Android draft used a hand-built HTTP client and kept feature state in a Compose helper. After the requested stack was clarified, that draft was replaced with a Hilt-injected ViewModel/repository/Retrofit implementation.
- The first backend test run revealed that importing the Fastify app factory also started the listening server. The listener was moved to `server.ts`; the factory is now safe to inject into tests.
- The first Android compile caught missing Compose state imports after the ViewModel refactor. Those were fixed, and the Android debug APK build passed.
- npm audit identified vulnerable initial Nodemailer, Zod and Vitest ranges. Nodemailer and Zod were upgraded, Vitest and its Vite peer were upgraded, and the final audit reported zero vulnerabilities.
- PDF text-extraction libraries were unavailable in the initial environment. The PDF was rendered to page images and reviewed visually before implementation.
- The supplied GitHub repository returned no refs to anonymous `git ls-remote`, and the configured `gh` account token is invalid. No source was published, and no PR was opened.
- No Android Emulator or Docker executable is available here. The Android app compiled, and backend tests/build/audit ran, but a live emulator-to-backend flow and Compose/Mailpit stack were not run.

## Time spent

Rough actual elapsed work for this implementation: **about 30 minutes**.

- Planning and PDF review: about 5 minutes.
- Implementation and documentation: about 18 minutes.
- Builds, tests and dependency review: about 5 minutes.
- Final review and submission preparation: about 2 minutes.
