# BoardGame

Aplicativo Android em Kotlin usando Jetpack Compose desenvolvido como projeto de exemplo para FIAP.

## Visão geral

- Nome do pacote: `br.com.fiap.rm552857.boardgame`
- Plataforma: Android
- Linguagem: Kotlin
- UI: Jetpack Compose
- Persistência: Room

## Estrutura do projeto

- `app/src/main/java/br/com/fiap/rm552857/boardgame/`
  - `MainActivity.kt`
  - `features/boardgame/` - lógica de dados e apresentação do recurso de board game
- `app/src/main/res/` - recursos de layout, tema e imagens
- `app/build.gradle.kts` - configurações do módulo Android
- `build.gradle.kts` / `settings.gradle.kts` - configuração do Gradle

## Como executar

1. Abra o projeto no Android Studio.
2. Sincronize o Gradle.
3. Conecte um dispositivo Android ou inicie um emulador.
4. Execute o app (`Run > Run 'app'`).

## Dependências principais

- AndroidX Core
- AndroidX Lifecycle
- Jetpack Compose
- Material3
- Room
- Kotlin KSP

## Notas

- O arquivo `local.properties` é ignorado pelo Git e deve conter o caminho do SDK Android local.
- O projeto utiliza o `libs.versions.toml` para gerenciar dependências.

## Contribuições

Contribuições são bem-vindas: abra issues ou envie pull requests com melhorias.
