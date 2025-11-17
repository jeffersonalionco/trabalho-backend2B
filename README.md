# Sistema de Comanda de Restaurante

Sistema simples e didático para gerenciamento de comandas de restaurante desenvolvido com Spring Boot.

**Autor**: Jefferson Alinco  
**Instituição**: Universidade Paranaense - Unipar  
**Trabalho Acadêmico**

## Requisitos Implementados

✅ **CRUD completo com persistência no banco de dados** - CRUD de Produtos implementado
✅ **Documentação Swagger** - Todos os endpoints documentados
✅ **Tarefas agendadas** - 2 métodos agendados (fixedRate e cron)
✅ **Spring Security** - Autenticação básica HTTP implementada

## Tecnologias

- Java 17
- Spring Boot 3.5.7
- Spring Data JPA
- Spring Security
- PostgreSQL
- Lombok
- SpringDoc OpenAPI (Swagger)

## Configuração do Banco de Dados

1. Crie um banco de dados PostgreSQL chamado `comanda_restaurante`:

```sql
CREATE DATABASE comanda_restaurante;
```

2. Configure as credenciais no arquivo `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/comanda_restaurante
spring.datasource.username=postgres
spring.datasource.password=postgres
```

## Como Executar

1. Certifique-se de que o PostgreSQL está rodando
2. Execute o projeto:

```bash
./mvnw spring-boot:run
```

Ou usando Maven:

```bash
mvn spring-boot:run
```

3. Acesse a aplicação em: `http://localhost:8080`
