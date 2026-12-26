# sf-apache-camel-kafka-yaml-dsl

A study of Apache Camel routes written in the YAML DSL, consuming from Kafka with duplicate messages skipped.

```mermaid
flowchart LR
    T[(Kafka topic: test)] --> C[Camel route: kafka-consumer]
    C --> I{header id already seen?}
    I -->|no| L[log the message]
    I -->|yes| D[skip]
```

The route is in `src/main/resources/routes/kafka-routes.yaml`. It uses Camel's idempotent consumer with
`KafkaIdempotentRepository`, keyed by the `id` header.

## Stack

Kotlin, Java 21, Spring Boot 3.5, Apache Camel 4.12, Kafka.

## Status

Early work. The consumer route is in place; the producer route is commented out, and the hexagonal layers
(domain, application, infrastructure) are only a skeleton.

## Run

`compose.yaml` starts Kafka, a schema registry, Kafka UI (port 9090) and MongoDB.

```bash
docker compose up -d
```

Create the two topics before the first run: `test` carries the messages and `test-idempotent` stores the ids already
seen.

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --create --topic test
```

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --create --topic test-idempotent
```

```bash
./gradlew bootRun
```

To try it, publish a message with an `id` header to the `test` topic, using Kafka UI, and publish it again with the
same `id`: the second one should not be logged.
