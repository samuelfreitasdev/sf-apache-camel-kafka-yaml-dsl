# GitHub Copilot Code Agent – Instructions

These are the project-specific development guidelines for GitHub Copilot Code Agent. Follow these instructions strictly to ensure maintainability, testability, and architectural integrity.

---

## 1. Architecture

- This is a small study of Apache Camel routes. Keep it simple: do not add layers, ports or adapters that no route uses.
- Define routes in the YAML DSL, under `src/main/resources/routes/`.
- Take addresses and other settings from the application configuration; do not hard-code them in routes.

---

## 2. Change Management

- Maintain a `CHANGELOG.md` at the root of the repository.
- Follow the [Keep a Changelog](https://keepachangelog.com/en/1.0.0/) format.
- Update the changelog with every **significant** commit, including:
    - `Added` for new features.
    - `Changed` for changes in existing functionality.
    - `Fixed` for bug fixes.
    - `Removed` for deprecated features.

---

## 3. Testability

- Add or update tests with every change.
- Check route behaviour with **integration tests** against a real Kafka broker (`localhost:9092`, as in CI).
- Prefer tests that need no broker when only the route definition is being checked.

---

## 4. Best Practices for Kotlin and Spring Boot

- Use idiomatic Kotlin:
    - `data class`, `sealed class`, `object`, `extension functions`, etc.
- Follow Kotlin style conventions; `./gradlew spotlessApply` formats the code.
- Use **constructor-based dependency injection** with Spring Boot.
- Keep code:
    - **Clean**
    - **Modular**
    - **Single-responsibility**
- Document:
    - Complex logic within code via comments or KDoc.

---

_These guidelines are mandatory for all contributors and automation tools interacting with this repository._
