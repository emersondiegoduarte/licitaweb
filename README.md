# Licitaweb

Projeto Java com arquitetura **multi-modulo Maven** para os servicos de licitacao.

## Stack

- Java 25
- Maven (com Maven Wrapper `mvnw`)
- Spring Boot 4.0.5
- Spring Web MVC
- JUnit (testes via starter de teste do Spring)

## Estrutura Multi-Modulo

Este repositorio e um projeto **multi-modulo**.

- **Modulo principal (agregador):** `licitaweb`
  - `groupId`: `com.seplag`
  - `artifactId`: `licitaweb`
  - `packaging`: `pom`
  - Responsavel por centralizar versoes, plugins e os submodulos.

- **Submodulos:**
  - `mapa-de-preco` (porta `8080`)
  - `planejamento` (porta `8081`)
  - `licitacao` (porta `8082`)
  - `ata` (porta `8083`)

## Como Executar

### 1) Build de todos os modulos (pela raiz)

Na raiz do projeto (`licitaweb`):

```bash
mvn clean install
```

Se preferir usar Maven Wrapper, execute pelo wrapper de um modulo apontando para o `pom.xml` da raiz:

```bash
./mapa-de-preco/mvnw -f pom.xml clean install
```

### 2) Executar um submodulo

Exemplo com `mapa-de-preco`:

```bash
cd mapa-de-preco
./mvnw spring-boot:run
```

Repita o mesmo fluxo para os demais submodulos:

```bash
cd planejamento && ./mvnw spring-boot:run
cd licitacao && ./mvnw spring-boot:run
cd ata && ./mvnw spring-boot:run
```

## Observacoes

- O modulo principal `licitaweb` e um agregador (`packaging` `pom`) e nao uma aplicacao Spring Boot executavel.
- Cada submodulo sobe como uma aplicacao Spring Boot independente na sua propria porta.
