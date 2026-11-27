
# 🏋️ Treino API

API REST desenvolvida com Java e Spring Boot para gerenciamento de alunos, treinos e exercícios, aplicando conceitos de desenvolvimento Back-End, arquitetura em camadas e persistência de dados.

O projeto foi desenvolvido com o objetivo de colocar em prática conceitos fundamentais de desenvolvimento de APIs REST, organização de código, relacionamentos entre entidades e integração com banco de dados.

---

## 🚀 Sobre o Projeto

A Treino API é uma aplicação Back-End voltada ao gerenciamento de treinos, permitindo trabalhar com estruturas de alunos, treinos e exercícios por meio de uma API REST.

Durante o desenvolvimento, foram aplicados conceitos de programação orientada a objetos, organização de responsabilidades entre camadas, mapeamento de entidades e operações envolvendo banco de dados.

O projeto também trabalha com uma lógica de progressão de cargas, buscando sugerir ajustes com base no desempenho registrado, contribuindo para o acompanhamento da evolução nos treinos.

---

## 🛠️ Tecnologias Utilizadas

- ☕ Java
- 🌱 Spring Boot
- 📦 Maven
- 🗄️ Spring Data JPA
- 💾 H2 Database
- 🔗 API REST
- 📖 Swagger / OpenAPI

---

## 🏗️ Arquitetura do Projeto

O projeto utiliza uma organização em camadas, separando as responsabilidades para facilitar a manutenção, compreensão e evolução da aplicação.

### Controller

Responsável por receber as requisições HTTP, disponibilizar os endpoints da API e direcionar as operações para a camada responsável pelas regras de negócio.

### Service

Responsável por concentrar as regras de negócio da aplicação, processar informações e coordenar as operações realizadas pela API.

### Repository

Responsável pela comunicação com o banco de dados, utilizando o Spring Data JPA para facilitar as operações de persistência e consulta.

### Model

Representa as entidades da aplicação e seus atributos, além de definir os relacionamentos utilizados na estrutura do banco de dados.

---

## 📚 Estrutura de Entidades

### 👤 Aluno

Representa o aluno cadastrado na aplicação, servindo como base para o gerenciamento e associação dos treinos.

### 🏋️ Treino

Representa os treinos cadastrados e suas respectivas estruturas, permitindo organizar os exercícios que compõem cada rotina.

### 💪 ExercicioTreino

Representa os exercícios associados aos treinos, permitindo estruturar e organizar os exercícios dentro de cada rotina.

---

## 🔗 Relacionamentos

A aplicação utiliza relacionamentos entre entidades para estruturar os dados e representar a associação entre alunos, treinos e exercícios.

Esses relacionamentos são implementados utilizando as anotações do Java Persistence API (JPA), permitindo que o Hibernate gerencie a persistência e a associação entre os objetos e as tabelas do banco de dados.

---

## 📈 Progressão de Carga

Uma das funcionalidades trabalhadas no projeto é a lógica de progressão de carga.

A aplicação utiliza o desempenho registrado para auxiliar na sugestão de evolução das cargas utilizadas nos exercícios, trabalhando com ajustes de peso e arredondamento para incrementos de 0,25 kg.

Essa lógica permite aplicar conceitos de programação, processamento de dados e regras de negócio dentro de uma aplicação Back-End.

---

## 🗄️ Banco de Dados

O projeto utiliza o H2 Database, um banco de dados que permite executar e testar a aplicação durante o desenvolvimento.

A integração com o banco é realizada por meio do Spring Data JPA, que facilita o gerenciamento das entidades e das operações de persistência.

---

## 📖 Documentação da API

O projeto utiliza Swagger / OpenAPI para auxiliar na documentação e visualização dos endpoints da API, facilitando a compreensão e os testes das requisições.

---

## ▶️ Como Executar o Projeto

### Pré-requisitos

- Java instalado
- IDE compatível com Java, como IntelliJ IDEA

### 1. Clone o repositório

```bash
git clone https://github.com/LeonardoAugusto1/Treino-Api.git
```

### 2. Acesse a pasta do projeto

```bash
cd Treino-Api
```

### 3. Execute a aplicação

Abra o projeto na sua IDE e execute a classe principal da aplicação Spring Boot.

---

## 🎯 Objetivo de Aprendizado

Este projeto faz parte da minha jornada de aprendizado em desenvolvimento Back-End com Java, permitindo colocar em prática conceitos como:

- Desenvolvimento de APIs REST.
- Programação Orientada a Objetos.
- Java e Spring Boot.
- Arquitetura em camadas.
- Persistência de dados com Spring Data JPA.
- Mapeamento de entidades e relacionamentos.
- Integração com banco de dados.
- Organização e estruturação de projetos Back-End.
- Implementação de regras de negócio.

---

## 👨‍💻 Desenvolvedor

Desenvolvido por [Leonardo Augusto](https://github.com/LeonardoAugusto1), estudante de Ciência da Computação e desenvolvedor Back-End em formação, com foco em Java e Spring Boot.

---
