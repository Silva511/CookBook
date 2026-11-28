# CookBook

Aplicação Android de receitas, desenvolvida no âmbito da Licenciatura em Engenharia Informática (UPBeja).

## Funcionalidades

- Gestão de categorias de receitas (listar e criar)
- Gestão de receitas
- Dados guardados localmente no dispositivo (base de dados Room)

## Tecnologias

- **Kotlin**
- **Jetpack Compose** + Material 3 (interface)
- **Room** (base de dados local)
- **Hilt** (injeção de dependências)
- Arquitetura **MVVM** (ViewModel + Repository)

## Estrutura

```
app/src/main/java/com/example/cookbookapp/
├── data/local/      # Room: AppDatabase, DAOs e repositório
├── di/              # Módulos Hilt
├── model/           # Entidades (Recipe, Category)
├── viewmodel/       # ViewModels
└── ui/              # Ecrãs, navegação e tema
```

## Como executar

1. Clonar o repositório:
   ```bash
   git clone https://github.com/Silva511/CookBook.git
   ```
2. Abrir a pasta no **Android Studio**.
3. Esperar pela sincronização do Gradle e executar num emulador ou dispositivo (Android 7.0+, API 24).

## Autor

- **Evandro Rocha** — [GitHub](https://github.com/Silva511) · [LinkedIn](https://www.linkedin.com/in/evandro-rocha-2559bb34b)
- **Neyvaldo Gomes**
- **Ivanilson Graça**
