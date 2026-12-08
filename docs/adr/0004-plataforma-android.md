# 0004 — Plataforma Android

**Decisão.** `minSdk` 26 (Android 8.0, aprovado em 05/12/2026). `targetSdk` 36
(Android 16), exigido pela Google Play para apps novos desde 31/08/2026.
`compileSdk` 37.1, porque as versões estáveis atuais do Compose (BOM 2026.12.00)
exigem compilar contra essa API. Compilar contra uma API mais nova não muda o
comportamento do app em execução, que é definido pelo `targetSdk`. Os valores
ficam em `build-logic` (`ProjectConfig`).

**Consequência.** A exigência de `targetSdk` sobe todo ano; a atualização entra
no planejamento anual.
