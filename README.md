# Sistema de Biblioteca (POO em Java)

Este é um projeto simples de um Sistema de Gerenciamento de Biblioteca, desenvolvido em Java puro para demonstrar os conceitos fundamentais da Programação Orientada a Objetos (POO).

## Conceitos de POO Aplicados

* **Classes e Objetos:** `Livro`, `Usuario`, `Emprestimo` e `Biblioteca` são classes que modelam entidades do sistema.
* **Encapsulamento:** Os atributos das classes (ex: `titulo` em `Livro`) são privados e acessados por métodos públicos (`getters`/`setters`).
* **Abstração:** As classes focam apenas nos atributos e comportamentos essenciais para o funcionamento da biblioteca.
* **Composição:** A classe `Biblioteca` *possui* listas (`ArrayList`) de objetos `Livro`, `Usuario` e `Emprestimo`, gerenciando o ciclo de vida deles dentro do sistema.

## Funcionalidades

* Cadastro de novos livros no acervo.
* Cadastro de novos usuários no sistema.
* Busca de livros por ISBN.
* Realização de empréstimos (marcando o livro como indisponível).
* Realização de devoluções (marcando o livro como disponível novamente).
* Impressão do estado atual do acervo.

## Como Executar

Você precisará do **JDK (Java Development Kit)** instalado em sua máquina.

1.  Clone ou baixe este repositório.

2.  Abra seu terminal e navegue até a pasta raiz do projeto (`ProjetoBiblioteca/`).

3.  Crie um diretório para os arquivos compilados (ex: `bin`):
    ```sh
    mkdir bin
    ```

4.  Compile todos os arquivos `.java` e direcione a saída para o diretório `bin`:
    ```sh
    javac -d bin src/main/java/com/biblioteca/model/*.java src/main/java/com/biblioteca/service/*.java src/main/java/com/biblioteca/Main.java
    ```

5.  Execute a classe `Main` principal, informando ao Java onde encontrar as classes compiladas (usando a flag `-cp` para *classpath*):
    ```sh
    java -cp bin com.biblioteca.Main
    ```

6.  Você verá a saída do console demonstrando os empréstimos e devoluções.