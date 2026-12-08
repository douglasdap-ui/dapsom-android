# 0006 — Compilação e testes no GitHub Actions

**Contexto.** O ambiente onde o código é escrito não consegue baixar o Android
SDK (o servidor `dl.google.com`, que também hospeda o Google Maven, é bloqueado
pela rede desse ambiente).

**Decisão.** O GitHub Actions é a fonte de verdade: todo pull request roda
formatação, Lint, testes e os builds debug e release. Uma fase só é declarada
compilada ou testada com o resultado do CI. Testes em aparelho real são feitos
no Android Studio do Douglas, com roteiro em cada PR.

**Consequência.** Correções de build passam por um ciclo de CI; os PRs são
pequenos para manter esse ciclo curto. O repositório é público desde
08/12/2026, então os executores padrão do Actions não consomem cota.
