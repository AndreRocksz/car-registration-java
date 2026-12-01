
# Cadastro de Carros em Java

## Sobre o projeto

Sistema de cadastro de carros desenvolvido em Java como atividade prática da unidade de Programação Orientada a Objetos (POO) do curso de desenvolvimento back-end.

O programa permite cadastrar até 50 carros, armazenando os objetos em um vetor e exibindo um resumo com os nomes dos veículos, a quantidade cadastrada e a soma dos seus preços.

## Objetivos

- Aplicar conceitos de programação orientada a objetos.
- Criar classes, atributos, construtores e métodos.
- Trabalhar com encapsulamento e métodos getters.
- Armazenar objetos em um vetor.
- Validar regras de negócio.
- Percorrer coleções utilizando estruturas de repetição.
- Calcular valores acumulados.

## Funcionalidades

- Cadastro de até 50 carros.
- Validação da quantidade de carros informada.
- Registro do nome e preço de cada veículo.
- Armazenamento dos objetos em memória.
- Exibição dos nomes dos carros cadastrados.
- Exibição da quantidade total de carros.
- Cálculo e exibição da soma dos preços.

## Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

## Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Classes e objetos
- Encapsulamento
- Construtores
- Métodos getters
- Vetores de objetos
- Estruturas condicionais
- Laços for e do-while
- Scanner
- Variáveis acumuladoras

## Estrutura do projeto

```text
car-registration-java/
├── src/
│   ├── Carro.java
│   └── CadastroCarros.java
├── .gitignore
└── README.md
```

## Como executar

### Pré-requisitos

- JDK 17 ou superior.
- IntelliJ IDEA ou terminal com Java configurado.

### Executando pelo IntelliJ IDEA

1. Clone ou baixe este repositório.
2. Abra o projeto no IntelliJ IDEA.
3. Configure o JDK, caso necessário.
4. Acesse a classe CadastroCarros.java.
5. Execute o método main.
6. Siga as instruções exibidas no console.

### Executando pelo terminal

Na raiz do projeto, compile as classes:

```bash
javac -encoding UTF-8 -d out src/Carro.java src/CadastroCarros.java
```

Em seguida, execute:

```bash
java -cp out CadastroCarros
```

## Exemplo de execução

```text
Carros cadastrados:
1. Honda Civic
2. Toyota Corolla
3. Fiat Uno

Total de carros cadastrados: 3
Soma dos precos: R$ 240000.00
```

## Regras de negócio

- O sistema permite cadastrar entre 1 e 50 carros.
- Cada carro possui nome e preço.
- Os dados são armazenados em um vetor de objetos.
- Os dados permanecem em memória durante a execução.
- O sistema não utiliza banco de dados.

## Autor

André Franco da Rocha

Projeto desenvolvido para fins educacionais durante o curso de desenvolvimento back-end.
https://github.com/AndreRocksz/car-registration-java.git