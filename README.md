# Gerador de Senhas - Backend API

Este é o backend do projeto de gerador de senhas, uma **API RESTful** desenvolvida com **Spring Boot** em Java.

A API é responsável por gerar senhas seguras e aleatórias com base em critérios fornecidos pelo cliente (como tamanho e tipos de caracteres).

---

### Tecnologias

* **Java 21**
* **Spring Boot** (última versão estável)
* **Maven** (gerenciador de dependências)

---

### Como Executar Localmente

Para rodar este projeto na sua máquina, siga os passos abaixo:

**Pré-requisitos:**

* Java Development Kit (JDK) 21 ou superior
* Maven

**Passos:**

1.  Clone este repositório:
    ```sh
    git clone [https://github.com/alanasilva88/password-generator-backend.git](https://github.com/alanasilva88/password-generator-backend.git)
    cd password-generator-backend
    ```

2.  Execute a aplicação usando o Maven Wrapper:
    ```sh
    ./mvnw spring-boot:run
    ```

A aplicação será iniciada na porta `8080` e estará pronta para receber requisições.

---

### Endpoint da API

A API possui um único endpoint para gerar senhas.

#### **POST** `/api/password/generate`

Este endpoint recebe um objeto JSON no corpo da requisição com as configurações da senha.

**Corpo da Requisição (`Request Body`):**

```json
{
  "length": 12,
  "includeUppercase": true,
  "includeLowercase": true,
  "includeNumbers": true,
  "includeSymbols": false
}