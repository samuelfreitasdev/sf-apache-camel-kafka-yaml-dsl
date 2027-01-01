[English](README.md) | **Português**

# sf-apache-camel-kafka-yaml-dsl

[![build](https://github.com/samuelfreitasdev/sf-apache-camel-kafka-yaml-dsl/actions/workflows/build.yml/badge.svg)](https://github.com/samuelfreitasdev/sf-apache-camel-kafka-yaml-dsl/actions/workflows/build.yml)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

Um estudo de rotas Apache Camel escritas em YAML DSL, consumindo do Kafka e ignorando mensagens duplicadas.

```mermaid
flowchart LR
    T[(Kafka topic: test)] --> C[Camel route: kafka-consumer]
    C --> I{header id já visto?}
    I -->|não| L[registra a mensagem no log]
    I -->|sim| D[ignora]
    I <--> S[(Kafka topic: test-idempotent)]
```

A rota está em `src/main/resources/routes/kafka-routes.yaml`. Ela usa o idempotent consumer do Camel com
`KafkaIdempotentRepository`, usando o header `id` como chave. É um estudo inicial: só existe o consumidor.

## Stack

Kotlin, Java 21, Spring Boot 4, Apache Camel 4.24, Kafka.

## Como rodar

Você precisa de JDK 21 e Docker. O `compose.yaml` sobe o Kafka, um schema registry e o Kafka UI (porta 9090).

```bash
docker compose up -d
```

Crie os dois tópicos antes da primeira execução: `test` leva as mensagens e `test-idempotent` guarda os ids já
vistos. A aplicação não sobe sem eles.

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --create --topic test
```

```bash
docker exec kafka kafka-topics --bootstrap-server localhost:9092 --create --topic test-idempotent
```

```bash
./gradlew bootRun
```

## Experimente

Publique uma mensagem com o header `id`; a aplicação registra `CONSUMER  hello`:

```bash
printf 'id:42\thello\n' | docker exec -i kafka kafka-console-producer --bootstrap-server localhost:9092 --topic test --reader-property parse.headers=true --reader-property headers.key.separator=:
```

Rode o mesmo comando de novo: a segunda mensagem tem o mesmo `id` e não aparece no log.

## Configuração

O endereço do broker é `spring.kafka.bootstrap-servers` (padrão `localhost:9092`):

```bash
SPRING_KAFKA_BOOTSTRAP_SERVERS=broker:9092 ./gradlew bootRun
```

## Desenvolvimento

```bash
./gradlew spotlessApply
```

```bash
./gradlew build
```

Os testes precisam do Kafka em `localhost:9092` com os dois tópicos.

## Como contribuir

Veja [CONTRIBUTING.pt-BR.md](CONTRIBUTING.pt-BR.md), o [Código de Conduta](CODE_OF_CONDUCT.pt-BR.md) e a
[Política de Segurança](SECURITY.pt-BR.md). As mudanças estão em [CHANGELOG.md](CHANGELOG.md).

## Licença

Publicado sob a [Licença MIT](LICENSE).
