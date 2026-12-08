# 0005 — Ferramentas de build

**Decisão.**
- Android Gradle Plugin 9.5.3 (estável). O 9.6 ainda está em preview.
- Kotlin embutido do AGP 9: o plugin `org.jetbrains.kotlin.android` não é aplicado.
- Kotlin 2.4.21. O 2.5.0 saiu em 02/12/2026; ficamos uma versão atrás até KSP,
  Hilt e Room confirmarem compatibilidade.
- Gradle Wrapper 9.9.3 com checksum fixado.
- Formatação com Spotless + ktlint (estilo `ktlint_official`) e Android Lint com
  avisos tratados como erro.
- detekt fica de fora por enquanto: a versão estável (1.23.x) não suporta
  Kotlin 2.4; será reavaliado quando o detekt 2 for estável.
- Somente versões estáveis no `gradle/libs.versions.toml`.
