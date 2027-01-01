[English](CONTRIBUTING.md) | **Português**

# Como contribuir

Relatos de erro, ideias, documentação e código são bem-vindos, em português ou inglês.

## Regras básicas

- Este projeto segue o [Código de Conduta](CODE_OF_CONDUCT.pt-BR.md).
- Abra uma issue antes de uma mudança grande, para combinar a abordagem.
- Problemas de segurança vão pelo [SECURITY.pt-BR.md](SECURITY.pt-BR.md), nunca por issue pública.

## Preparando o ambiente

Requisitos: JDK 21 e Docker. Suba o Kafka e crie os tópicos como descrito no [README](README.pt-BR.md#como-rodar),
depois:

```shell
./gradlew build
```

Os testes precisam desse broker em `localhost:9092`. Pare a aplicação antes de rodá-los: os dois leem o tópico `test`
no mesmo grupo de consumo.

## Fazendo uma mudança

1. Faça um fork e crie uma branch a partir da `main` (`feat/...`, `fix/...`, `docs/...`).
2. Mantenha a mudança focada e adicione ou atualize testes.
3. Rode `./gradlew spotlessApply` e depois `./gradlew build`.
4. Registre no [CHANGELOG.md](CHANGELOG.md) o que muda para quem usa.
5. Abra um pull request usando o modelo. O CI precisa passar.

Mensagens de commit e títulos de pull request seguem [Conventional Commits](https://www.conventionalcommits.org).

Ao contribuir, você concorda que seu trabalho é publicado sob a [Licença MIT](LICENSE).
