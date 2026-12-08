# 0001 — Clean Architecture + MVVM em módulos Gradle

**Contexto.** O DAPSom combina fontes de música diferentes (aparelho, catálogos
licenciados, plataformas externas) e precisa crescer sem reescrever o núcleo.

**Decisão.** Quatro camadas (presentation, domain, data, infrastructure) com
dependência em um só sentido. Projeto multi-módulo: `app`, `core:*`, `domain:*`,
`data:*`, `provider:*`, `feature:*`, com convention plugins em `build-logic`.
Interface em Jetpack Compose com ViewModels (MVVM).

**Regras de dependência.**
1. `feature` depende só de `domain`, `core:ui`, `core:designsystem` e `core:model`.
2. `domain` é Kotlin puro, sem Android.
3. `data` implementa as interfaces de `domain`.
4. `provider` implementa as interfaces de fonte e não conhece telas; provedores
   não dependem uns dos outros.
5. `core:media` recebe apenas `MediaItem` com URI resolvida.

**Consequências.** Mais módulos e configuração inicial maior; em troca, cada
fornecedor pode ser adicionado ou removido sem tocar no player nem nas telas.
