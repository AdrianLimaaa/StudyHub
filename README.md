
# StudyHub 📚

O **StudyHub** é uma aplicação desenvolvida em Java para organizar e gerenciar materiais de estudo por meio de uma interface de terminal.

O projeto tem como objetivo colocar em prática os fundamentos da linguagem Java, Programação Orientada a Objetos, Collections, validação de dados e separação de responsabilidades em camadas.

## Funcionalidades

- Cadastrar materiais de estudo com nome, descrição, link, tópico e tags.
- Listar todos os materiais cadastrados.
- Buscar materiais pelo identificador (ID).
- Filtrar materiais por tópico e tag.
- Editar nome, descrição, link e tópico de materiais existentes.
- Adicionar e remover tags de materiais cadastrados.
- Excluir materiais pelo ID.
- Navegar pelas funcionalidades por meio de um menu interativo.

### Validações e normalização

- Nome e tópico são obrigatórios.
- Descrição, link e tags são opcionais.
- Espaços nas extremidades dos textos são removidos.
- Links sem protocolo recebem `https://` automaticamente.
- Tags são armazenadas em letras maiúsculas, utilizando `Set` para evitar duplicatas.
- Buscas por tópico ignoram diferenças entre maiúsculas e minúsculas.
- Buscas por tag utilizam a mesma padronização aplicada ao cadastro.
- IDs são gerados pelo Repository e não podem ser alterados após a primeira atribuição.
- Na edição pelo terminal, pressionar Enter mantém o valor atual do campo.

## Tecnologias e conceitos

- Java
- Programação Orientada a Objetos (POO)
- Java Collections (`List`, `ArrayList`, `Set`, `HashSet`, `Map` e `HashMap`)
- Encapsulamento e cópias defensivas
- Construtores e validação de atributos
- Exceções (`IllegalArgumentException` e `IllegalStateException`)
- Injeção de dependência por construtor
- Separação de responsabilidades em camadas
- Git e GitHub para versionamento

## Estrutura do projeto

```text
StudyHub/
├── src/
│   ├── model/
│   │   └── Material.java
│   ├── repository/
│   │   └── MaterialRepository.java
│   ├── service/
│   │   └── MaterialService.java
│   ├── view/
│   │   └── View.java
│   └── Main.java
└── README.md
```

### Responsabilidades das camadas

- **Model:** representa os materiais, valida seus atributos e controla suas tags.
- **Repository:** armazena os materiais em memória utilizando `HashMap` e realiza operações de consulta, cadastro e exclusão.
- **Service:** coordena as operações, incluindo a atualização dos materiais.
- **View:** recebe as entradas do usuário, apresenta os menus e exibe os resultados no terminal.

A classe `Main` inicializa e conecta os componentes da aplicação.

## Como executar

**Pré-requisito:** possuir um JDK compatível com o código. O desenvolvimento e os testes manuais foram realizados utilizando OpenJDK 26.

1. Clone o repositório:

```bash
git clone https://github.com/AdrianLimaaa/StudyHub.git
```

2. Abra o projeto no IntelliJ IDEA.
3. Configure o JDK do projeto.
4. Execute a classe `Main.java`.

O menu interativo será apresentado no terminal.

## Exemplo de utilização

```text
========= STUDYHUB =========
1 - Cadastrar material
2 - Listar todos os materiais
3 - Buscar material por ID
4 - Buscar material por Tópico
5 - Buscar material por Tag
6 - Excluir material
7 - Editar material
0 - Sair
```

### Exemplo de material cadastrado

```text
ID: 1
Nome: Java Collections
Descrição: Estudo de List, Set e Map
Link: https://github.com
Tópico: Java
Tags: [JAVA, BACKEND]
```

### Edição de materiais

Ao selecionar a opção `7`, o usuário informa o ID do material e pode alterar nome, descrição, link e tópico.

Pressionar Enter sem preencher um campo mantém seu valor anterior.

Após a atualização, o sistema disponibiliza um submenu para adicionar ou remover tags.

## Evolução do projeto

### v0.1.0 — Primeira versão funcional

- Cadastro e exclusão de materiais.
- Listagem e buscas por ID, tópico e tag.
- Armazenamento em memória utilizando `ArrayList`.
- Organização inicial em camadas.

### v0.2.0 — Validações e melhorias

- Migração do armazenamento de `ArrayList` para `HashMap`.
- Implementação de validações no Model.
- Normalização de nome, descrição, link e tópico.
- Migração das tags para `Set` e `HashSet`.
- Padronização das tags em letras maiúsculas.
- Melhoria nas buscas por tópico e tag.
- Implementação da edição de materiais.
- Inclusão de operações para adicionar e remover tags.
- Refatoração da View para reduzir código duplicado.
- Realização de testes funcionais manuais.

## Limitações da versão atual

- Os dados permanecem apenas em memória e são perdidos quando a aplicação é encerrada.
- Não existe integração com banco de dados.
- O tratamento de exceções e entradas inválidas ainda é limitado; algumas entradas podem encerrar a execução.
- A normalização dos links não garante que a URL seja válida ou esteja acessível.
- O `HashMap` não garante a ordem de listagem dos materiais.
- Não existe autenticação nem gerenciamento de usuários.
- Ainda não existem testes automatizados.

## Próximas melhorias

Entre as melhorias futuras estão:

- Evolução do tratamento de exceções.
- Testes automatizados com JUnit.
- Validação mais rigorosa de URLs.
- Melhorias no encapsulamento e na persistência de dados.
- Desenvolvimento de uma API REST com Spring Boot.
- Integração com PostgreSQL.
- Desenvolvimento de uma interface web.

## Status

**Versão:** v0.2.0 — Aplicação de terminal em Java puro.

As principais funcionalidades foram verificadas por meio de testes manuais.

O projeto continua em evolução como parte do aprendizado e da prática de desenvolvimento Backend Java.
