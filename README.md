**English** | [Português](README.pt-BR.md)

# sf-apache-camel-kafka-yaml-dsl

[![build](https://github.com/samuelfreitasdev/sf-apache-camel-kafka-yaml-dsl/actions/workflows/build.yml/badge.svg)](https://github.com/samuelfreitasdev/sf-apache-camel-kafka-yaml-dsl/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

A study of Apache Camel routes written in the YAML DSL, consuming from Kafka with duplicate messages skipped.

```mermaid
flowchart LR
    T[(Kafka topic: test)] --> C[Camel route: kafka-consumer]
    C --> I{header id already seen?}
    I -->|no| L[log the message]
    I -->|yes| D[skip]
    I <--> S[(Kafka topic: test-idempotent)]
```

The route is in `src/main/resources/routes/kafka-routes.yaml`. It uses Camel's idempotent consumer with
`KafkaIdempotentRepository`, keyed by the `id` header. It is an early study: there is only the consumer.

## Stack

Kotlin, Java 21, Spring Boot 4, Apache Camel 4.24, Kafka.

## Run

You need JDK 21 and Docker. `compose.yaml` starts Kafka, a schema registry and Kafka UI (port 9090).

```bash
docker compose up -d
```

Create the two topics before the first run: `test` carries the messages and `test-idempotent` stores the ids
already seen. The application does not start without them.

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --create --topic test
```

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --create --topic test-idempotent
```

```bash
./gradlew bootRun
```

## Try it

Publish a message with an `id` header; the application logs `CONSUMER  hello`:

```bash
printf 'id:42\thello\n' | docker exec -i kafka kafka-console-producer --bootstrap-server localhost:9092 --topic test --reader-property parse.headers=true --reader-property headers.key.separator=:
```

Run the same command again: the second message has the same `id` and is not logged.

## Configuration

The broker address is `spring.kafka.bootstrap-servers` (default `localhost:9092`):

```bash
SPRING_KAFKA_BOOTSTRAP_SERVERS=broker:9092 ./gradlew bootRun
```

## Development

```bash
./gradlew spotlessApply
```

```bash
./gradlew build
```

The tests need Kafka on `localhost:9092` with both topics.

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md), the [Code of Conduct](CODE_OF_CONDUCT.md) and the
[Security Policy](SECURITY.md). Changes are listed in [CHANGELOG.md](CHANGELOG.md).

## License

Released under the [MIT License](LICENSE).
