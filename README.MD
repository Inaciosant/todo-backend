[![Java](https://img.shields.io/badge/Java-26-007396?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.0.5-6DB33F?logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-4169E1?logo=postgresql&logoColor=white)](https://www.postgresql.org/)
[![Gradle](https://img.shields.io/badge/Gradle-Build-02303A?logo=gradle&logoColor=white)](https://gradle.org/)
[![Docker](https://img.shields.io/badge/Docker-Compose-2496ED?logo=docker&logoColor=white)](https://www.docker.com/)

# Todo Backend - API de Tarefas (Spring Boot)

API REST para gerenciamento de tarefas, desenvolvida com Spring Boot, JPA/Hibernate e PostgreSQL.

## Sumario

- [Visao Geral](#visao-geral)
- [Tecnologias](#tecnologias)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Pre-requisitos](#pre-requisitos)
- [Como Rodar a API](#como-rodar-a-api)
- [Como Testar os Endpoints](#como-testar-os-endpoints)
- [Regras de Retorno HTTP](#regras-de-retorno-http)
- [Testes Automatizados](#testes-automatizados)
- [Documentacao da API](#documentacao-da-api)
- [Print da API](#print-da-api)

## Visao Geral

Esta API permite:

- Criar tarefas
- Listar tarefas
- Buscar tarefa por ID
- Atualizar tarefa
- Deletar tarefa

Cada tarefa possui os campos:

- id
- nome
- descricao
- status
- observacoes
- dataCriacao
- dataAtualizacao

## Tecnologias

- Java 26 (toolchain do projeto)
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- PostgreSQL
- H2 (apenas para testes)
- JUnit 5
- Gradle Wrapper

## Estrutura do Projeto

- Codigo da aplicacao: [src/main/java/com/inaciodec/todo_backend](src/main/java/com/inaciodec/todo_backend)
- Configuracao principal: [src/main/resources/application.properties](src/main/resources/application.properties)
- Script SQL de apoio: [src/database/script.sql](src/database/script.sql)
- Testes: [src/test/java/com/inaciodec/todo_backend](src/test/java/com/inaciodec/todo_backend)
- Docker Compose (PostgreSQL): [compose.yaml](compose.yaml)
- Documentacao HTML da API: [src/docs/todo-documentation.html](src/docs/todo-documentation.html)

## Pre-requisitos

Antes de executar o projeto, instale:

- Docker Desktop (com Docker Compose)
- Java 26 (ou compativel com o toolchain)

Observacao: o banco PostgreSQL e executado via Docker.

## Como Rodar a API

### 1. Subir o banco com Docker

No diretorio raiz do projeto, execute:

```bash
docker compose up -d db
```

Isso vai subir um container PostgreSQL com as configuracoes de [compose.yaml](compose.yaml):

- Banco: todo_db
- Usuario: admin
- Senha: 123
- Porta: 5432

### 2. Rodar a aplicacao Spring Boot

No Windows (PowerShell ou CMD):

```bash
.\gradlew.bat bootRun
```

No Linux/macOS:

```bash
./gradlew bootRun
```

A API sobe por padrao em:

- http://localhost:8080

### 3. Encerrar ambiente

Para parar a API: interrompa o processo no terminal (Ctrl + C).

Para parar o banco:

```bash
docker compose down
```

## Como Testar os Endpoints

Base URL:

- http://localhost:8080/tarefas

### 1. Listar tarefas

Metodo: GET

```bash
curl -X GET "http://localhost:8080/tarefas"
```

### 2. Criar tarefa

Metodo: POST

```bash
curl -X POST "http://localhost:8080/tarefas" \
	-H "Content-Type: application/json" \
	-d '{
		"nome": "Planejar entrega do projeto",
		"descricao": "Organizar backlog, revisar requisitos e definir prioridade",
		"status": "PENDENTE",
		"observacoes": "Reuniao com equipe marcada para segunda-feira"
	}'
```

### 3. Atualizar tarefa

Metodo: PUT

```bash
curl -X PUT "http://localhost:8080/tarefas/1" \
	-H "Content-Type: application/json" \
	-d '{
		"nome": "Teste atualizado",
		"descricao": "Primeira tarefa atualizada",
		"status": "CONCLUIDA",
		"observacoes": "Concluida antes do prazo"
	}'
```

### 4. Deletar tarefa

Metodo: DELETE

```bash
curl -X DELETE "http://localhost:8080/tarefas/1"
```

## Regras de Retorno HTTP

- POST /tarefas
	- 201 Created quando cria com sucesso
- GET /tarefas
	- 200 OK
- GET /tarefas/{id}
	- 200 OK quando encontrado
	- 404 Not Found quando nao existe
- PUT /tarefas/{id}
	- 200 OK quando atualizado
	- 404 Not Found quando nao existe
- DELETE /tarefas/{id}
	- 204 No Content quando removido
	- 404 Not Found quando nao existe

## Testes Automatizados

Rodar todos os testes:

```bash
.\gradlew.bat test
```

Rodar um teste especifico (exemplo):

```bash
.\gradlew.bat test --tests "*TarefaControllerIntegrationTest"
```

## Documentacao da API

### Visualizar no navegador

Abra o arquivo:

- [src/docs/todo-documentation.html](src/docs/todo-documentation.html)

### Link para download da documentacao

- [Baixar documentacao HTML](src/docs/todo-documentation.html?raw=1)

## Print da API

![Print da documentacao da API](src/docs/print-api.png)

