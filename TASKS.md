# NeuroNest — Master Tasks Checklist

## Phase 1: Project Foundation
- [x] Check system environment (Java 21, Maven, Node, Git)
- [x] Initialize Git repository and link to `https://github.com/vamsikiran1234/NeuroNest.git`
- [x] Create root `.gitignore`, `.env.example`, and `docker-compose.yml` (PostgreSQL 16)
- [x] Initialize Spring Boot 3.3.5 backend with Maven (`pom.xml`, Java 21, Spring Web, Security, JPA, Validation, Flyway, PostgreSQL, Actuator)
- [x] Initialize React 18 + TypeScript frontend with Vite, Tailwind CSS, dependencies
- [x] Verify frontend build and backend build
- [x] Commit & push Phase 1 to GitHub

## Phase 2: Design System & Accessibility Engine ("My Comfort")
- [x] Setup Tailwind CSS with custom 50–900 accessible color scales and 6 sensory theme presets
- [x] Implement typography system (Nunito Sans, Atkinson Hyperlegible, OpenDyslexic, System fonts)
- [x] Build global accessibility store with Zustand (font size, letter spacing, line height, theme, sound, reduced motion, quiet mode)
- [x] Build accessible UI primitives using Radix UI (dialogs, switches, tabs, sliders, buttons, cards)
- [x] Create responsive navigation layout (Desktop sidebar, mobile bottom bar, header comfort shortcuts)
- [x] Verify accessibility compliance (WCAG AA contrast, focus indicators, keyboard navigation, reading ruler)
- [x] Commit & push Phase 2 to GitHub

## Phase 3: Authentication & User Management
- [x] Implement database schema with Flyway (`users`, `roles`, `user_roles`, `refresh_tokens`, `audit_logs`)
- [x] Spring Security configuration with stateless JWT authentication and BCrypt
- [x] Auth endpoints: Register, Login, Refresh, Logout, Forgot Password, Reset Password
- [x] Role-Based Access Control (`ROLE_USER`, `ROLE_PARENT_OR_GUARDIAN`, `ROLE_ADMIN`)
- [x] Frontend Auth state (Zustand), login/register forms with React Hook Form + Zod
- [x] Role-aware route guards (`ProtectedRoute`) for learner, guardian, and admin routes
- [x] Commit & push Phase 3 to GitHub

## Phase 4: Personalization & Onboarding
- [x] Database schema for `user_profiles`, `user_preferences`, `accessibility_settings`, `user_goals`
- [x] Multi-step onboarding wizard (Young Explorers, Independent Learners, Everyday Companion)
- [x] Interests selection, goals selection, sensory/accessibility setup
- [x] User Profile and preferences backend API endpoints
- [x] Personalized Home Dashboard ("My Space") with customizable activity cards, greeting, quiet mode
- [x] Commit & push Phase 4 to GitHub

## Phase 5: Educational Game Hub & 8 Playable Games
- [x] Game database schema (`games`, `game_categories`, `game_sessions`, `game_favorites`, `game_achievements`)
- [x] Backend game session API (start session, complete session, history, favorites)
- [x] Frontend Game Hub: category filtering, search, difficulty indicators
- [x] Core Reusable Game Engine (`GameContainer`, `useGameSession`, Web Audio API `soundUtils`)
- [x] Game 1: **Memory Garden** (working memory & card matching)
- [x] Game 2: **Emotion Explorer** (socio-emotional recognition & coping choices)
- [x] Game 3: **Word Builder** (phonics & word formation with Web Speech TTS)
- [x] Game 4: **Number Garden** (visual counting, comparison, arithmetic)
- [x] Game 5: **Focus Garden** (selective attention in calm scenes)
- [x] Game 6: **Pattern Detective** (sequence completion & logic puzzles)
- [x] Game 7: **Story Builder** (narrative choices with Web Speech TTS)
- [x] Game 8: **Daily Life Simulator** (executive function: bag packing & shopping)
- [x] Commit & push Phase 5 to GitHub

## Phase 6: Learning Corner & Daily Journey
- [x] Learning Module database schema (`learning_contents`, `saved_learning_contents`, `learning_categories`)
- [x] Learning Corner UI (chunked reading layouts, standard/simplified toggle, Web Speech API TTS)
- [x] Daily Journey database schema (`routines`, `routine_steps`, `user_tasks`)
- [x] Routine & Task Management API (CRUD, step completion, auto-seeded starter routines)
- [x] Interactive task planner with visual timeline, daily checklist, positive reinforcement
- [x] My Growth Progress Dashboard (Recharts bar & radar charts, milestone cards)
- [x] Commit & push Phase 6 to GitHub

## Phase 7: AI Integration (Google Gemini + Deterministic Fallbacks)
- [x] Spring `RestClient` integration with Google Gemini API (`GeminiApiClient`, `AiProperties`, prompt instructions, timeouts)
- [x] Text Simplification Service (`POST /api/v1/ai/simplify`)
- [x] Executive Task Breakdown Service (`POST /api/v1/ai/breakdown-task`)
- [x] Game Recommendation Service (`POST /api/v1/ai/recommend-games`)
- [x] Supportive Assistant Q&A (`POST /api/v1/ai/ask`) with non-PII `AiInteractionMetadata` telemetry
- [x] Graceful offline deterministic fallbacks when API key is missing or provider is unavailable
- [x] Frontend AI Assistant interface with user consent banner and Web Speech TTS
- [x] Commit & push Phase 7 to GitHub

## Phase 8: Guardian Support & Administration
- [x] Guardian database schema (`guardian_relationships`, `consent_records`)
- [x] Guardian portal (dependent account linking, consent management, activity summary review)
- [x] Child privacy safeguards (privacy controls, no raw journal/conversation leakage)
- [x] Admin dashboard (user management, audit logs, system telemetry & health overview)
- [x] Admin RBAC security enforcement (`@PreAuthorize("hasRole('ROLE_ADMIN')")`)
- [x] Commit & push Phase 8 to GitHub

## Phase 9: Testing, Accessibility & Security Verification
- [x] Backend unit test suite (16 JUnit 5 tests across Auth, AI, Games, Guardian, Learning, and Routines)
- [x] Frontend unit test suite (16 Vitest tests across Auth, Accessibility, Games, Learning/Routines, AI, and Guardian)
- [x] Accessibility verification (WCAG AA contrast, Atkinson/OpenDyslexic fonts, reading ruler, reduced motion, quiet mode)
- [x] Responsive design verification (desktop sidebar, mobile bottom bar, role-based navigation)
- [x] Commit & push Phase 9 to GitHub

## Phase 10: Documentation & Deployment Configuration
- [x] Complete root `README.md` with system overview, architecture diagrams, setup guide
- [x] Detailed documentation in `/docs` (`ARCHITECTURE.md`, `DATABASE.md`, `API.md`, `AI_INTEGRATION.md`, `GAME_ENGINE.md`, `ACCESSIBILITY.md`, `DEPLOYMENT.md`)
- [x] Multi-stage Dockerfiles (`frontend/Dockerfile`, `backend/Dockerfile`) & `frontend/nginx.conf`
- [x] Production-ready `docker-compose.yml`
- [x] GitHub Actions CI workflow (`.github/workflows/ci.yml`)
- [x] Final verification and push to GitHub repository

## Optional Future Enhancements
- [ ] Playwright end-to-end browser test suite
- [ ] Testcontainers PostgreSQL integration tests
- [ ] Live cloud deployment & Lighthouse/k6 performance benchmarking
