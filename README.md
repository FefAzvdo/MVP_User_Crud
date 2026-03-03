# Projeto MVP Crud Usuário

Este projeto é uma API RESTful para gerenciamento de usuários, desenvolvida com **Spring Boot** e **JDBI**. Ele foi estruturado seguindo as melhores práticas de arquitetura em camadas para garantir organização, facilidade de manutenção e escalabilidade.

## 🏗️ Arquitetura do Projeto

O projeto é dividido em camadas bem definidas, cada uma com uma responsabilidade específica. Imagine que cada camada é um "especialista" em uma parte do processo.

### 1. Camada de Controlador (`Controller`)
- **O que faz:** É a porta de entrada da aplicação. Ela recebe as requisições (pedidos) do cliente (como um navegador ou aplicativo) e envia a resposta final.
- **Arquivo Exemplo:** `UsuarioController.java`
- **Responsabilidade:** Validar o caminho da URL, os verbos HTTP (GET, POST, PUT, DELETE) e repassar o trabalho para a camada de Serviço.

### 2. Camada de Serviço (`Service`)
- **O que faz:** É o "cérebro" da aplicação. Aqui fica toda a lógica de negócio.
- **Arquivo Exemplo:** `UsuarioService.java`
- **Responsabilidade:** Decidir o que deve ser feito. Por exemplo, antes de deletar um usuário, o Serviço verifica se ele realmente existe. Se não existir, ele decide lançar um erro amigável.

### 3. Camada de Repositório (`Repository`)
- **O que faz:** É o especialista em banco de dados. Ela não entende de regras de negócio, apenas sabe como salvar, buscar ou deletar dados no PostgreSQL.
- **Arquivo Exemplo:** `UsuarioRepository.java` (Interface usando JDBI)
- **Responsabilidade:** Executar os comandos SQL (`SELECT`, `INSERT`, `UPDATE`, `DELETE`) de forma eficiente.

### 4. Camada de Modelo (`Model / Entity`)
- **O que faz:** Representa como o dado é guardado no banco de dados. É o "molde" do usuário.
- **Arquivo Exemplo:** `Usuario.java`
- **Responsabilidade:** Definir os campos (ID, Nome) que existem na tabela do banco de dados.

### 5. DTOs (Data Transfer Objects)
- **O que faz:** São objetos usados apenas para transportar dados entre o cliente e o servidor.
- **Arquivos Exemplo:** `UsuarioRequestDto.java` (entrada) e `UsuarioResponseDto.java` (saída).
- **Por que usar?** Para não expor diretamente o modelo do banco de dados e para enviar apenas as informações necessárias para quem pediu.

### 6. Mappers
- **O que faz:** São tradutores. Eles transformam um DTO em um Modelo e vice-versa.
- **Arquivo Exemplo:** `UsuarioMapper.java`

---

## 🔄 Fluxo de uma Requisição (Exemplo: Buscar Usuário por ID)

Imagine que você quer ver os dados do Usuário com ID 1:

1.  **Cliente:** Faz uma requisição `GET /usuario?usuarioId=1`.
2.  **Controller:** O `UsuarioController` recebe o ID 1 e chama o método `findUsuarioById` do `UsuarioService`.
3.  **Service:** 
    - O `UsuarioService` pede ao `UsuarioRepository` para buscar esse usuário.
    - Se o banco retornar vazio, o Service lança uma `UsuarioNotFoundException`.
    - Se encontrar, o Service recebe o dado e o devolve para o Controller.
4.  **Repository:** Executa o SQL `SELECT * FROM usuario WHERE usuarioid = 1` e mapeia o resultado para o objeto Java.
5.  **Exceção (Fallback):** Se o usuário não existir, o `GlobalExceptionHandler` captura o erro e envia uma mensagem bonita para o cliente: *"Usuário com ID 1 não encontrado"*, com o código HTTP 404 (Not Found).
6.  **Resposta Final:** O cliente recebe os dados em formato JSON ou a mensagem de erro.

---

## 🛠️ Tecnologias Utilizadas

- **Java 17+**: Linguagem principal.
- **Spring Boot**: Framework para facilitar a criação da aplicação e injeção de dependências.
- **JDBI v3**: Biblioteca para acesso ao banco de dados, permitindo escrever SQL puro de forma simples.
- **PostgreSQL**: Banco de dados relacional.
- **Lombok**: Para reduzir o código repetitivo (getters, setters, construtores).

---

## 🚀 Como este projeto ajuda no estudo?

Este projeto demonstra:
- Como separar responsabilidades (S.O.L.I.D).
- Como tratar erros de forma global e elegante.
- Como integrar o Spring Boot com ferramentas de banco de dados diferentes do padrão (JDBI em vez de JPA).
- Como renomear e refatorar um sistema inteiro mantendo a integridade.
