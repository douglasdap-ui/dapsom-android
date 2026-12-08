# 0002 — Fontes musicais da v1

**Contexto.** Termos verificados em 05/12/2026: YouTube, Spotify e SoundCloud
proíbem reprodução integrada, em segundo plano, offline ou misturada a outras
fontes. A API do Free Music Archive foi desativada. A API do Jamendo é gratuita
apenas para uso não comercial e proíbe acesso offline.

**Decisão (aprovada pelo Douglas em 05/12/2026).**
- Biblioteca local do aparelho e Internet Archive, respeitando a licença de cada item.
- YouTube, Spotify e SoundCloud apenas por redirecionamento ao app ou site oficial.
- Jamendo: consulta formal pendente; o módulo `provider:jamendo` fica vazio e
  marcado como pendente até a resposta por escrito.

**Proibido.** Extração de áudio, download não autorizado, contorno de anúncios,
assinaturas ou DRM, APIs não documentadas.
