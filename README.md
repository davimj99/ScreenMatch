# Screenmatch

Projeto de estudos desenvolvido durante a formação da Alura, com uma aplicação de console em Java para consultar séries na OMDb, listar temporadas e episódios e exibir episódios ordenados pela avaliação informada pela API.

## Sobre o projeto

O Screenmatch é um projeto de estudos da Alura voltado à prática de Java. Ao informar um título no terminal, o usuário pode consultar os dados retornados pela OMDb e explorar os episódios de cada temporada. O projeto permite praticar consumo HTTP, conversão de JSON e processamento de coleções com Streams.

## Funcionalidades

- Busca de uma série pelo título e exibição dos dados mapeados da série.
- Consulta sequencial das temporadas e listagem dos episódios retornados.
- Exibição de uma lista de até cinco episódios, excluindo avaliações `N/A`.

A ordenação atual compara as avaliações como texto, em ordem decrescente. O programa executa uma busca por inicialização.

## Tecnologias

| Tecnologia | Uso |
| --- | --- |
| Java 17 | Linguagem, HTTP Client e Streams |
| Spring Boot 4.2.1 | Inicialização da aplicação |
| Jackson 2.21.10 | Conversão de JSON em records |
| Maven Wrapper | Build e execução via Maven |
| JUnit e Spring Boot Test | Teste de carregamento do contexto |
| OMDb API | Fonte externa dos dados de séries |

Não há banco de dados ou persistência local implementados.

## Arquitetura

O código é organizado por responsabilidade. A classe de inicialização aciona `Principal`, que conduz a interação e utiliza os serviços de HTTP e conversão. Os records em `model` representam os dados recebidos.

```mermaid
flowchart TD
    A[ScreenmatchApplication] --> B[Principal]
    B --> C[ConsumoAPI]
    C --> D[OMDb API]
    B --> E[ConverteDados]
    E -. implementa .-> F[IConverteDados]
    E --> G[DadosSerie / DadosTemporada / DadosEpisodio]
```

## Fluxo de funcionamento

```mermaid
sequenceDiagram
    actor U as Usuário
    participant P as Principal
    participant H as ConsumoAPI
    participant O as OMDb
    participant J as ConverteDados
    U->>P: Informa o título
    P->>H: Solicita dados da série
    H->>O: Requisição HTTP
    O-->>H: JSON
    H-->>P: Corpo da resposta
    P->>J: Converte dados da série
    loop Para cada temporada
        P->>H: Solicita temporada
        H->>O: Requisição HTTP
        O-->>H: JSON
        H-->>P: Corpo da resposta
        P->>J: Converte temporada
    end
    P-->>U: Exibe temporadas e episódios ordenados
```

## Pré-requisitos

- JDK 17 ou superior compatível com a versão do Spring Boot utilizada.
- Conexão com a internet para consultar a OMDb e baixar dependências no primeiro build.
- Chave de acesso válida à OMDb.

O Maven Wrapper está incluído no repositório.

## Instalação e configuração

Clone o repositório e entre no diretório, substituindo a URL pela do repositório disponível para você.

```bash
git clone <url-do-repositorio>
cd screenmatch
```

A implementação atual define a chave da OMDb em `Principal.java`, no campo `API_KEY`. Para usar uma chave própria, ajuste esse campo na sua cópia local. Não publique a chave. A aplicação ainda não lê essa configuração de uma variável de ambiente. Não é necessário configurar banco de dados.

## Como executar

No Windows, pelo PowerShell

```powershell
.\mvnw.cmd spring-boot:run
```

No Linux ou macOS

```bash
./mvnw spring-boot:run
```

Digite o nome da série quando solicitado e pressione Enter. Os resultados aparecem no terminal. A aplicação não oferece interface web.

## Testes

Execute a suíte com o Maven Wrapper.

```powershell
.\mvnw.cmd test
```

Em Linux ou macOS, use `./mvnw test`. O teste existente usa `@SpringBootTest` para verificar o carregamento do contexto. Não há testes específicos de consulta à OMDb ou de ordenação no código de teste atual.

## Estrutura de diretórios

```text
.
├── .mvn/wrapper/                 # Configuração do Maven Wrapper
├── src/
│   ├── main/
│   │   ├── java/br/com/davidev/screenmatch/
│   │   │   ├── ScreenmatchApplication.java
│   │   │   ├── principal/Principal.java
│   │   │   ├── model/           # Records de série, temporada e episódio
│   │   │   └── service/         # Cliente HTTP e conversão JSON
│   │   └── resources/application.properties
│   └── test/java/br/com/davidev/screenmatch/
│       └── ScreenmatchApplicationTests.java
├── mvnw
├── mvnw.cmd
└── pom.xml                      # Dependências e build
```

## Melhorias futuras

- Mover a chave da OMDb para configuração externa.
- Tratar respostas de erro e títulos não encontrados antes de processar os dados.
- Comparar avaliações numericamente e adicionar testes para a ordenação e conversão de dados.

## Autor

David Luiz Souza · [GitHub](https://github.com/davimj99) · [LinkedIn](https://linkedin.com/in/davisouza99)
