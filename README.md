# Green Explorer — AI Travel Studio

Personal travel planning web application built with Spring Boot, Vaadin, PostgreSQL, and an OpenAI-compatible API.

## Features

- Register, sign in, sign out, profile, BCrypt password hashing, and role-based access.
- Manage personal journeys: create, read, edit, delete, search, filter, and sort.
- Generate travel plans with AI, review and edit drafts before saving.
- Destination covers and profile photos with image preview and zoom.
- Read-only administrator directory and journey inspection.
- Interactive travel calendar, departure countdown, estimated budget dashboard, and persistent packing checklist.

AI outputs are suggestions, not live prices or bookings.

## Technology

Java 25 · Spring Boot 4.1.2 · Vaadin 25.3.4 · PostgreSQL · Maven Wrapper · JUnit · Karibu Testing 2.7.3 · H2 2.5.250 (tests) · JaCoCo 0.8.14.

The application separates domain, use cases, adapters, configuration, and UI layers.

## Local setup (Windows PowerShell)

1. Install JDK 25 and PostgreSQL, and create the database `proyek_pbo2026_travelplanner`.
2. Copy `.env.example` to `.env` only if `.env` does not already exist. Set the actual database and administrator credentials locally. The administrator password must have at least 8 characters and at most 72 UTF-8 bytes; use a strong, unique password.
3. Set the permitted AI endpoint, key and model if using Generate AI. Manual journey management works without AI credentials.
4. Run:

```powershell
.\mvnw.cmd clean verify
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.servlet.multipart.max-file-size=2MB --spring.servlet.multipart.max-request-size=3MB"
```

Open `http://localhost:8080/`. Schema initialization creates required tables and the initial administrator. Existing passwords are not reset by changing `.env`.

## Tests and coverage

```powershell
.\mvnw.cmd clean verify
Start-Process ".\target\site\jacoco\index.html"
```

Historical local JaCoCo result recorded on 28 November 2026 (before the final compliance patches; rerun clean verify for current results):

| Counter | Covered | Total | Coverage |
| --- | ---: | ---: | ---: |
| Instructions | 4279 | 4279 | 100% |
| Branches | 408 | 408 | 100% |
| Lines | 658 | 658 | 100% |
| Methods | 205 | 205 | 100% |
| Classes | 40 | 40 | 100% |

This is the configured JaCoCo scope, excluding `framework/view` and `framework/auth`. UI functional and access-control tests remain important. The result is not a guarantee of absence of defects. Reproduce the result with the coverage gate in `pom.xml`.

## CI/CD and deployment

Project identifier: `ifs25048-proyek-pbo2026-springboot-travelplanner`.
Java package: `org.delcom.ifs25048springboottravelplanner` (unchanged).

`Jenkinsfile` defines eight stages: Checkout, Build & Test, Trivy Security Scan, SonarQube Analysis, Quality Gate, Package Application, Publish Application, and Deploy Application. Post actions report the outcome. The build runs `./mvnw -B clean verify -Pproduction` with JDK 25. The pipeline publishes `latest-app.zip` and `app.jar` and redeploys through Delcom. It requires configured Jenkins credentials, webhook, SonarQube server and quality gate webhook, and Delcom deployment environment variables. The existing website and deployment credential ID are unchanged by the naming patch. The production domain is https://ifs25048-pbo2026-travelplanner.s1if.cloud (previous deployment; current build must be verified separately).

## Naming migration

Do not overwrite the real `.env` with `.env.example`. Back up the existing database and restore into the new database before changing `DB_DATABASE`. Keep the old database and upload directory until the new environment is verified. Rename the existing GitHub repository and update the local Git remote and Jenkins SCM URL; update the existing SonarQube project key with an administrator account before pushing the new configuration. Do not create a duplicate pipeline or deploy from two jobs concurrently. Production database settings are separate from local settings; migrate production only with a verified backup, maintenance window, and authorized access. Delcom upload storage may be temporary. Never commit database dumps, `.env`, tokens, real passwords, or personal uploaded images.

Final compliance changes must pass `clean verify`, functional tests and the production pipeline before claiming readiness. Historical coverage and deployment results do not establish the results of the new build.
