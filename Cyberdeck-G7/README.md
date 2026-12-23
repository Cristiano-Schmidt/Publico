# Cyberdeck G7 — dois atalhos Android
Este projeto gera dois APKs de depuração (debug), um para MATE CPU e outro para XFCE.
Eles solicitam autorização `com.termux.permission.RUN_COMMAND` e executam o seletor existente em `~/.cyberdeck-g7-switch.sh`.

**Pré-requisitos no G7:** Termux instalado; `allow-external-apps=true` em `~/.termux/termux.properties`; script seletor já instalado. Os APKs não instalam distribuições Linux.

**Segurança:** somente conceda RUN_COMMAND se confiar no aplicativo. Salve arquivos antes de alternar, pois a sessão anterior pode ser encerrada.

Build na nuvem: GitHub Actions > Build Cyberdeck G7 APKs. Ao final baixe o artifact `Cyberdeck-G7-APKs` contendo `Cyberdeck_MATE_CPU.apk` e `Cyberdeck_XFCE.apk`.
