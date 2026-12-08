# 0004 — Plataforma Android

**Decisão.** `minSdk` 26 (Android 8.0, aprovado em 05/12/2026). `compileSdk` e
`targetSdk` 36 (Android 16), exigidos pela Google Play para apps novos desde
31/08/2026. Os valores ficam em `build-logic` (`ProjectConfig`).

**Consequência.** A exigência de `targetSdk` sobe todo ano; a atualização entra
no planejamento anual.
