# 0007 — Ajustes aprovados para a Etapa 2

Aprovados pelo Douglas em 08/12/2026, a partir do briefing da Etapa 2:

- **A.** A Etapa 2 entrega a primeira versão funcional (biblioteca local, player,
  recursos pessoais, Internet Archive, redirecionamentos e 11 telas).
- **B.** O grupo de módulos `integration/` passa a se chamar `provider/`.
- **C.** `InternetArchiveMusicSource` é a primeira implementação de `CatalogMusicSource`.
- **D.** Entidades `MusicTrack`, `PlaylistTrack` e `LicenseInformation`.
- **E.** `Download` fica para a Etapa 7; configurações no DataStore.
- **F.** License Manager em `domain:license` com implementação em `core:license`.
- **G.** Nada entra na `main` sem pull request, CI verde e aprovação do Douglas.
- **H.** Permissões de mídia, notificação, serviço em primeiro plano e internet
  entram nas fases que as usam.
