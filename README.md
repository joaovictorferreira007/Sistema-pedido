# Sistema de Pedidos

Projeto Java desenvolvido para atividade acadêmica utilizando CRUD completo, MySQL, JDBC e consumo de API externa.

---

# Funcionalidades

## Cliente
- Cadastrar cliente
- Listar clientes
- Atualizar cliente
- Excluir cliente

## Pedido
- Cadastrar pedido
- Listar pedidos
- Atualizar pedido
- Excluir pedido

---

# Tecnologias Utilizadas

- Java 17
- Maven
- MySQL
- JDBC
- Gson
- Dotenv
- API ViaCEP

---

# Estrutura do Projeto

```txt
src/main/java

dao
model
service
util
```

---

# Banco de Dados

## Criar banco

```sql
CREATE DATABASE sistema_pedidos;
```

## Criar tabelas

```sql
USE sistema_pedidos;

CREATE TABLE cliente (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL,
    cep VARCHAR(20),
    cidade VARCHAR(100)
);

CREATE TABLE pedido (
    id INT PRIMARY KEY AUTO_INCREMENT,
    descricao VARCHAR(255) NOT NULL,
    valor DOUBLE NOT NULL,
    cliente_id INT,
    FOREIGN KEY (cliente_id) REFERENCES cliente(id)
);
```

---

# Configuração do .env

Criar um arquivo `.env` na raiz do projeto:

```env
DB_URL=jdbc:mysql://localhost:3306/sistema_pedidos
DB_USER=root
DB_PASSWORD=
```

---

# Dependências Maven

- mysql-connector-j
- dotenv-java
- gson

---

# Como Executar

## 1. Clonar o projeto

```bash
git clone URL_DO_REPOSITORIO
```

## 2. Abrir no IntelliJ

Abrir como projeto Maven.

## 3. Configurar banco MySQL

Criar o banco e as tabelas.

## 4. Configurar o .env

Preencher as informações de conexão.

## 5. Atualizar Maven

No IntelliJ:

```txt
Reload All Maven Projects
```

## 6. Executar

Rodar a classe:

```txt
Main.java
```

---

# API Utilizada

ViaCEP

https://viacep.com.br/

---

# Funcionalidades Extras

- Validação de email
- Validação de valor negativo
- Tratamento de exceções
- Busca automática de cidade pelo CEP

---

# Autor

João Victor Ferreira Da Silva.