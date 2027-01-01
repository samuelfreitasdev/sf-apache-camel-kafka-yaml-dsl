# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Fixed
- The Kafka and Kafka UI healthchecks in `compose.yaml` used tools the images do not have
- The YAML route and idempotent repository use `spring.kafka.bootstrap-servers` instead of `localhost:9092`

### Removed
- Schema registry service from `compose.yaml` and route folders that did not exist from `application.yml`
- Unused hexagonal skeleton (never released), the commented producer route, and the MongoDB, validation, resilience4j, coroutines, Jackson and timer dependencies

### Added
- MIT license, contributing guide, code of conduct, security policy, issue and pull request templates, and README in English and Portuguese
- GitHub Actions workflow that builds and tests against a Kafka service
- Integration test showing that a message with an id already seen is skipped
- Kafka integration with Apache Camel (camel-core, camel-kafka)
- Spring Boot configuration in YAML format
- Test environment configuration with separate application-test.yml

### Changed
- Pinned the Docker image versions in `compose.yaml`
- Migrated from application.properties to application.yml

## [0.1.0] - 2025-06-01

### Added 
- First release with foundational architecture and project setup.
