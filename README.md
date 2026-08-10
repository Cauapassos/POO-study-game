# POO Study Game

Projeto desenvolvido como trabalho acadêmico para a disciplina de Programação Orientada a Objetos (POO).

Além de cumprir a proposta da atividade, utilizei o desenvolvimento do jogo como uma oportunidade para estudar e praticar conceitos de Java, Programação Orientada a Objetos, organização de código, tratamento de exceções e desenvolvimento de uma aplicação desktop.

O objetivo deste repositório é registrar não apenas o resultado final do trabalho, mas também os principais conceitos estudados e aplicados durante o desenvolvimento.

---

## Sobre o Projeto

O projeto consiste em um jogo de batalha desenvolvido em Java, no qual o jogador pode selecionar diferentes personagens e armas para participar de batalhas.

Cada personagem possui características e comportamentos próprios, enquanto as armas possuem diferentes tipos e regras de utilização.

O desenvolvimento foi utilizado como uma forma prática de aplicar conceitos estudados em Programação Orientada a Objetos e compreender como esses conceitos podem ser utilizados na construção de uma aplicação.

---

## Objetivos de Estudo

Durante o desenvolvimento do projeto, foram estudados e praticados conceitos como:

- Programação Orientada a Objetos
- Classes e objetos
- Encapsulamento
- Herança
- Polimorfismo
- Abstração
- Classes abstratas
- Interfaces e abstrações
- Sobrescrita de métodos
- Modificadores de acesso
- Tratamento de exceções
- Exceções personalizadas
- Organização de código em pacotes
- Separação de responsabilidades
- Interface gráfica com Java Swing
- Manipulação de imagens e recursos
- Estruturas condicionais
- Arrays
- Strings
- Geração de valores aleatórios
- Métodos e atributos
- Tipos primitivos e tipos de referência
- Git e GitHub

---

# Estrutura do Projeto

O projeto foi dividido em diferentes pacotes de acordo com a responsabilidade de cada parte da aplicação.

```text
POO-study-game/
│
├── jogodesenvolvido/
│   ├── Main.java
│   ├── JogoDesenvolvido.java
│   ├── InOut.java
│   │
│   ├── domain/
│   │   ├── Personagens/
│   │   │   ├── Personagem.java
│   │   │   ├── DragaoAlado.java
│   │   │   ├── General.java
│   │   │   ├── LutSumo.java
│   │   │   ├── Mago.java
│   │   │   └── Soldado.java
│   │   │
│   │   └── armas/
│   │       ├── Arma_IF.java
│   │       ├── ArmaIncompativelException.java
│   │       ├── Desarmado.java
│   │       ├── Faca.java
│   │       ├── Fogo.java
│   │       ├── Fuzil.java
│   │       ├── Magia.java
│   │       └── Revolver.java
│   │
│   └── telas/
│       ├── TelaApresentacao.java
│       ├── TelaBatalha.java
│       ├── TelaSelecaoArma.java
│       ├── TelaSelecaoPersonagem.java
│       ├── dragao.png
│       ├── general.png
│       ├── mago.png
│       └── soldado.png
