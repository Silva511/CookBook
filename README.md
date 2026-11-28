# CookBook 🍳

Aplicação Android de receitas, com uma área de **administrador** para gerir os conteúdos e uma área de **utilizador** para descobrir, consultar e guardar receitas.

Protótipo funcional de alta fidelidade desenvolvido em grupo para a unidade curricular de **Interação Pessoa-Computador** (Licenciatura em Engenharia Informática, IPBeja, 2025). A aplicação foi avaliada com testes de usabilidade com utilizadores reais.

![Ecrãs da aplicação](docs/preview.jpg)

## Funcionalidades

### Administrador
- **Gestão de categorias:** criar, editar, ver e apagar categorias, cada uma com nome e imagem escolhida da galeria
- **Gestão de receitas:** criar e editar receitas dentro de cada categoria, com nome, tempo de preparação, ingredientes, instruções e imagem
- **Ecrã de confirmação** depois de cada operação
- Terminar sessão (logout)

### Utilizador
- **Página inicial** com pesquisa de receitas por nome e uma grelha com todas as receitas
- **Navegação inferior** com três secções: Home, Favoritos e Categorias
- **Categorias** com imagem; ao abrir uma, aparecem as receitas dessa categoria
- **Detalhes da receita** com imagem, tempo de preparação e dois separadores:
  - *Ingredientes*, em lista numerada
  - *Instruções*, passo a passo, com botões "Anterior" e "Seguinte"
- **Favoritos:** marcar receitas com o coração e vê-las todas num só ecrã

## Tecnologias

- **Kotlin**
- **Jetpack Compose** + Material 3 (interface)
- **Room** (base de dados local)
- **Hilt** (injeção de dependências)
- Arquitetura **MVVM** (Model-View-ViewModel)

## Estrutura

```
app/src/main/java/com/example/cookbookapp/
├── data/local/      # Room: AppDatabase, DAOs e repositório
├── di/              # Módulos Hilt
├── model/           # Entidades (Recipe, Category)
├── viewmodel/       # ViewModels
└── ui/              # Ecrãs, navegação e tema
```

## Mais capturas de ecrã

| Login do administrador | Nova receita | Sucesso |
|---|---|---|
| <img src="docs/screenshots/02-login-admin.jpg" width="220"> | <img src="docs/screenshots/04-nova-receita.jpg" width="220"> | <img src="docs/screenshots/07-sucesso.jpg" width="220"> |

## Como executar

1. Clonar o repositório:
   ```bash
   git clone https://github.com/Silva511/CookBook.git
   ```
2. Abrir a pasta no **Android Studio**.
3. Esperar pela sincronização do Gradle e executar num emulador ou dispositivo (Android 7.0+, API 24).

## Autores

- **Evandro Rocha** — [GitHub](https://github.com/Silva511) · [LinkedIn](https://www.linkedin.com/in/evandro-rocha-2559bb34b)
- **Ivanilson Da Graça**
- **Neyvaldo Gomes**
