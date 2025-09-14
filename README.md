# CondoEntrega

## 📖 Descrição do Projeto

CondoEntrega é uma aplicação desenvolvida em **Java** utilizando o framework **Spring Boot**, com foco na aplicação dos princípios de **Clean Architecture**. O sistema oferece funcionalidades para o gerenciamento de estabelecimentos e serviços, garantindo modularidade, testabilidade e manutenibilidade. Além disso, conta com APIs RESTful documentadas de forma interativa via Swagger.

---

## 🚀 Tecnologias Utilizadas

- **Java 24**: Linguagem principal para o desenvolvimento.
- **Spring Boot 3.4.5**: Framework para simplificar a criação de aplicações Java.
- **Spring Security**: Implementação de autenticação e autorização.
- **Gradle**: Ferramenta para automação de builds e gerenciamento de dependências.
- **PostgreSQL**: Banco de dados relacional para persistência de dados.
- **Flyway**: Controle de versão do banco de dados.
- **MapStruct**: Mapeamento automático entre objetos (DTOs e entidades).
- **Lombok**: Redução de código boilerplate (getters, setters, etc.).
- **SpringDoc**: Geração automática de documentação da API.
- **Docker**: Containerização da aplicação.
- **Docker Compose**: Orquestração de múltiplos containers.

---

## 🛠️ Estrutura do Projeto

O projeto segue os princípios da **Clean Architecture**, com as seguintes camadas:

- **Domínio**: Contém as entidades e regras de negócio.
- **Casos de Uso**: Implementa a lógica de aplicação.
- **Interface de Entrada**: Controladores REST responsáveis por receber requisições.
- **Interface de Saída**: Gateways para comunicação com a infraestrutura.

---

## ⚙️ Configuração do Ambiente

### Perfis de Ambiente

- **Dev**: Configurações locais definidas no arquivo `application-dev.yml`.
- **Railway**: Configurações para o ambiente de produção hospedado no Railway, definidas no arquivo `application-railway.yml`.

---

## ▶️ Como Executar Localmente

1. **Clone o repositório**:
   ```bash
   git clone https://github.com/luizfilipebp/condoentrega
   ```

2. **Navegue até o diretório do projeto**:
   ```bash
   cd condoentrega
   ```

3. **Execute o projeto**:
   ```bash
   ./gradlew bootRun
   ```

4. **Acesse a aplicação**:
    - API: [http://localhost:8081](http://localhost:8081)
    - Documentação Swagger: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

---

## 🐳 Execução com Docker

1. **Gere o arquivo JAR do projeto**:
   ```bash
   ./gradlew bootJar
   ```

2. **Construa a imagem Docker**:
   ```bash
   docker build -t condoentrega:latest .
   ```

3. **Execute o contêiner**:
   ```bash
   docker run -p 8080:8081 condoentrega:latest
   ```

---

## 📚 Documentação da API

A documentação interativa da API está disponível em:

- **Swagger UI**: [http://localhost:8081/swagger-ui.html](http://localhost:8081/swagger-ui.html)

---

## 🧪 Testes

Para executar os testes, utilize o comando:

```bash
./gradlew test
```

Os testes foram desenvolvidos utilizando o **JUnit**, garantindo a qualidade e o comportamento esperado do código.

---

## 🛡️ Qualidade de Código

- **Princípios SOLID**: Aplicados para garantir um código modular e de fácil manutenção.
- **Clean Architecture**: Estrutura que separa responsabilidades e facilita a escalabilidade.
- **Testes Automatizados**: Cobertura de testes unitários e de integração.

---

## 📝 Licença

Este projeto está licenciado sob a [MIT License](LICENSE).