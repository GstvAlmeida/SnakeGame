# Snake Game

Projeto final desenvolvido para a disciplina de **Linguagem de Programação 2**.
O jogo é uma implementação clássica do "Jogo da Cobrinha", desenvolvido em **Java** utilizando a biblioteca **Swing** para a interface gráfica e o padrão de arquitetura **MVC**.

## 🚀 Funcionalidades

- [x] Movimentação clássica e fluida.
- [x] Sistema de pontuação (Score).
- [x] Detecção de colisão (paredes e cauda).
- [x] Interface gráfica utilizando Java Swing.

## 🛠️ Arquitetura e Tecnologias

[cite_start]O projeto foi organizado utilizando o padrão **MVC (Model-View-Controller)** para garantir um código limpo e modular[cite: 1]:

* **Linguagem:** Java (JDK)
* **Interface:** Swing
* **Build:** Makefile

### Estrutura de Pacotes
Baseado na estrutura de diretórios do projeto:

* [cite_start]`src/modelo`: Contém a lógica das entidades (ex: Cobra, Comida, Tabuleiro)[cite: 1].
* [cite_start]`src/visao`: Responsável pela interface gráfica e renderização do jogo[cite: 1].
* [cite_start]`src/controle`: Gerencia a entrada do usuário e a integração entre modelo e visão[cite: 1].

## 📋 Pré-requisitos

* **Java JDK**.
* **Make**.
* **Swing**.

## ⚙️ Como rodar

- Compilar: make all
- Rodar: make run
- Compilar e rodar: make dev
- Remover objetos: make clean
