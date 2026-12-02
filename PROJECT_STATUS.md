# NeuroNest — Project Status

## Overview
**NeuroNest** is an AI-powered, accessible, personalized platform for neurodiverse individuals (supporting ASD, ADHD, Dyslexia, Dyscalculia, and diverse cognitive profiles). It features an interactive learning corner, 8 playable educational games, daily routine and task management, progress tracking, custom accessibility settings ("My Comfort"), Google Gemini AI workflows with deterministic offline fallbacks, and guardian/admin portals.

- **Repository**: [https://github.com/vamsikiran1234/NeuroNest.git](https://github.com/vamsikiran1234/NeuroNest.git)
- **Current Phase**: Phase 10 — Documentation & CI/CD Configuration (Completed)
- **Release Status**: Complete Local Full-Stack Application (Ready for Docker/Cloud Deployment)
- **Last Updated**: 2026-12-02

---

## Phase Roadmap & Current State

| Phase | Description | Status |
|-------|-------------|--------|
| **Phase 1** | Project Foundation, Monorepo Setup (Frontend + Backend + PostgreSQL + Docker Compose), Git Init | ✅ Completed |
| **Phase 2** | Design System, Accessible Themes, Typography Tokens, Radix UI Primitives ("My Comfort") | ✅ Completed |
| **Phase 3** | Authentication & User Management (Spring Security, JWT, Refresh Tokens, RBAC) | ✅ Completed |
| **Phase 4** | Personalization & Multi-Step Onboarding (3 Presentation Profiles, Home Dashboard) | ✅ Completed |
| **Phase 5** | Educational Game Hub & Reusable Game Engine (8 React/TypeScript Games + Web Audio API Synth) | ✅ Completed |
| **Phase 6** | Learning Corner (Simplified Reading, Web Speech TTS), Daily Journey (Routines/Tasks), My Growth | ✅ Completed |
| **Phase 7** | Google Gemini API Integration via Spring `RestClient` + Deterministic Offline Fallbacks | ✅ Completed |
| **Phase 8** | Guardian & Administration Dashboards (Consent Controls, Child Privacy, RBAC, Audit Logs) | ✅ Completed |
| **Phase 9** | Automated Unit Testing (16 JUnit 5 Backend Tests + 16 Vitest Frontend Tests) & Accessibility Checks | ✅ Completed |
| **Phase 10** | Production Hardening, DevOps (Multi-Stage Dockerfiles, Nginx, GitHub Actions CI), Documentation | ✅ Completed |

---

## Technical Architecture Summary

- **Frontend**: React 18 / TypeScript, Vite 5, Tailwind CSS, Radix UI, Framer Motion, Zustand, React Router v6, React Hook Form, Zod, Lucide React, Recharts.
- **Audio & Speech**: Pure HTML5 Web Audio API harmonic synthesizer (`soundUtils.ts`) + browser Web Speech API (`speechSynthesis`) for read-aloud narration.
- **Backend**: Java 21 LTS, Spring Boot 3.3.5, Spring Web, Spring Security, Spring Data JPA, Hibernate, Flyway, Spring Validation, Spring Boot Actuator, SpringDoc OpenAPI, Maven.
- **Database**: PostgreSQL 16+ with versioned Flyway migrations (`V1__init_schema.sql`, `V2__seed_learning_and_routines.sql`, 25 tables, 22 JPA entities).
- **Authentication**: Stateless JWT access tokens + rotating refresh tokens, BCrypt password hashing, RBAC (`ROLE_USER`, `ROLE_PARENT_OR_GUARDIAN`, `ROLE_ADMIN`).
- **AI Integration**: Google Gemini API via Spring `RestClient` (`GeminiApiClient.java`) with non-PII telemetry (`AiInteractionMetadata`) and deterministic offline fallbacks (works without an API key).
- **CI/CD & DevOps**: Multi-stage Docker builds, Docker Compose, Nginx reverse proxy with SPA fallback, GitHub Actions CI workflow.
