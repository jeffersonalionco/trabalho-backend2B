# Sistema de Comanda de Restaurante

Sistema simples e didático para gerenciamento de comandas de restaurante desenvolvido com Spring Boot.

**Autor**: Jefferson Alinco  
**Instituição**: Universidade Paranaense - Unipar  
**Trabalho Acadêmico**

## 📚 Documentação

- **[GUIA_USO.md](GUIA_USO.md)** - Guia completo passo a passo para usar o sistema pela primeira vez
- **[AUTOR.md](AUTOR.md)** - Informações sobre o autor e o projeto
- **[INSTRUCOES_POSTMAN.md](INSTRUCOES_POSTMAN.md)** - Instruções para importar e usar a collection do Postman
- **README.md** - Este arquivo com informações técnicas e visão geral

## 📮 Collection do Postman

Para facilitar os testes, foi criada uma collection completa do Postman:

- **Postman_Collection.json** - Collection com todos os 9 endpoints (7 principais + 2 extras)
- **Postman_Environment.json** - Variáveis de ambiente pré-configuradas

**Como usar**: Importe os arquivos no Postman seguindo as instruções em [INSTRUCOES_POSTMAN.md](INSTRUCOES_POSTMAN.md)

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
