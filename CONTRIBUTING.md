**English** | [Português](CONTRIBUTING.pt-BR.md)

# Contributing

Bug reports, ideas, docs and code are all welcome, in English or Portuguese.

## Ground rules

- This project follows the [Code of Conduct](CODE_OF_CONDUCT.md).
- Open an issue before a large change, so the approach can be discussed first.
- Security problems go through [SECURITY.md](SECURITY.md), never a public issue.

## Setting up

Requirements: JDK 21 and Docker. Start Kafka and create the topics as described in the [README](README.md#run), then:

```shell
./gradlew build
```

The tests need that broker on `localhost:9092`. Stop the application before running them: both read `test` in the
same consumer group.

## Making a change

1. Fork the repository and create a branch from `main` (`feat/...`, `fix/...`, `docs/...`).
2. Keep the change focused, and add or update tests.
3. Run `./gradlew spotlessApply` and then `./gradlew build`.
4. Record user-visible changes in [CHANGELOG.md](CHANGELOG.md).
5. Open a pull request using the template. CI must be green.

Commit messages and pull request titles follow [Conventional Commits](https://www.conventionalcommits.org).

By contributing you agree that your work is released under the [MIT License](LICENSE).
