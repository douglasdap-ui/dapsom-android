# Como contribuir

## Fluxo

1. Crie uma branch a partir da `main`: `etapa-2/<fase>-<assunto>`.
2. Faça commits pequenos no padrão Conventional Commits, em português:
   `feat:`, `fix:`, `build:`, `test:`, `docs:`, `refactor:`, `chore:`.
3. Rode `./gradlew spotlessCheck lint test assembleDebug` antes de abrir o PR.
4. Abra um pull request para a `main` com objetivo, arquivos, como testar e pendências.
5. O merge (squash) só acontece com CI verde e aprovação do responsável.

Nunca faça push direto na `main` nem reescreva o histórico dela.

## Regras do projeto

- Nenhuma integração musical sem verificar e registrar os termos do fornecedor.
- Nenhuma funcionalidade simulada apresentada como pronta e nenhum botão sem ação.
- Nenhum segredo, token ou chave de assinatura no repositório.
- Somente versões estáveis de bibliotecas, declaradas em `gradle/libs.versions.toml`.
- Decisões técnicas relevantes viram um ADR em `docs/adr/`.
