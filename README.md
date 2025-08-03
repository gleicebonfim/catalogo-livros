# Catálogo de Livros via Console

Aplicação em Java que permite buscar livros na API do Google Books, salvar em banco de dados SQLite e consultar via console.

## Funcionalidades
- Buscar livros por palavra-chave (API)
- Armazenar dados em SQLite
- Consultar livros por autor ou título
- Interface via console (5 opções)

## Tecnologias
- Java 17
- Maven
- SQLite
- Google Books API
- Gson / HttpClient

## Como executar
```bash
mvn compile
mvn exec:java -Dexec.mainClass="br.com.catalogo.App"
```
