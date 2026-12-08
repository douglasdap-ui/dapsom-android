# DAPSom

Aplicativo Android gratuito, sem anúncios, para ouvir música do próprio aparelho
e de catálogos com licença verificada. Projeto em desenvolvimento (Etapa 2).

## Requisitos

- Android Studio estável recente (testado com a linha 2026.2)
- JDK 17 ou superior
- Android SDK 36

## Como compilar

```bash
./gradlew assembleDebug        # gera o APK de debug
./gradlew spotlessCheck lint test   # mesmas verificações do CI
./gradlew spotlessApply        # corrige a formatação
```

O APK fica em `app/build/outputs/apk/debug/`.

## Estrutura

| Pasta | Conteúdo |
| --- | --- |
| `app/` | Aplicação, atividade principal e navegação |
| `build-logic/` | Convention plugins do Gradle (configuração comum dos módulos) |
| `gradle/libs.versions.toml` | Catálogo único de versões |
| `docs/adr/` | Decisões técnicas registradas |

Os módulos `core`, `domain`, `data`, `provider` e `feature` entram na fase 2.2.

## Fontes de música e licenças

- Biblioteca local do aparelho.
- Internet Archive, apenas itens com licença permitida (ver ADR 0003).
- YouTube, Spotify e SoundCloud: somente redirecionamento ao app oficial.
- Jamendo: **pendente** de autorização do fornecedor; nenhuma integração ativa.

Veja [docs/adr](docs/adr/README.md) e [CONTRIBUTING.md](CONTRIBUTING.md).
