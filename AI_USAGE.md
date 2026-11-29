# AI usage and time spent

## Tools and model

- OpenAI Codex desktop, GPT-6.
- Shell and patch tools for source edits and local builds.
- Web search limited to official Android, Google, and Square sources for Hilt, KSP, ViewModel coroutines and Retrofit setup.
- No coding agents or external AI services were used.

## Prompts and decisions that shaped the solution

1. Application Architecture: Build the app using Jetpack Compose for Android and a separate Node.js backend, preferably with TypeScript.

2. Android Architecture & Dependency Injection: Follow MVVM with a repository pattern, Hilt for dependency injection, and Retrofit for API integration. Keep APIs, repository interfaces, implementations, and constants in separate, well-organized packages.

3. UI Structure & Navigation: Organize Compose screens and reusable components into separate files. Use the Compose BOM and Navigation Compose. Ensure category selection opens the correct listing screen instead of repeating the category screen.

4. Navigation Experience: Maintain a stable top bar and implement smooth slide-in/slide-out transitions. Minimize unnecessary animations and visual fluctuations during navigation.

5. Search Improvements: Remove the Go button, implement 500 ms debounce, trigger searches only after a minimum of two characters, use rounded input fields, and display recent searches.

6. UI & Empty States: Add a centered icon and message for no search results. Maintain consistent styling between Search and Enquiry text fields.

7. Design System & Localization: Centralize screen-specific strings in Android string resources for multilingual support. Maintain a centralized CatalogueColors palette and reusable typography styles instead of hardcoding styles in individual Text calls.

8. Code Quality & Performance: Configure Android Lint and Detekt, resolve reported issues, remove explicit Detekt JVM target configuration when requested, avoid Kotlin !! assertions, use safe null handling, assign stable keys to lazy-list items, and minimize unnecessary recompositions.

9. Testing & Reliability: Add tests for critical user flows, including catalogue loading, category selection, search, enquiry submission and failure handling, and both empty and populated states of More to Explore.

## Time spent

Rough elapsed time for the initial implementation, before the follow-up UI and test work: **about 1 hour and 30 minutes**.

- Planning and PDF review: about 15 minutes.
- Implementation and documentation: about 60 minutes.
- Builds, tests and dependency review: about 10 minutes.
- Final review and submission preparation: about 5 minutes.
