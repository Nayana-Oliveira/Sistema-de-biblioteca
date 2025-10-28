package com.biblioteca;

import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import com.biblioteca.service.Biblioteca;

public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();

        Livro livro1 = new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", "978-0618640157");
        Livro livro2 = new Livro("1984", "George Orwell", "978-0451524935");
        Livro livro3 = new Livro("Duna", "Frank Herbert", "978-0441172719");

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        Usuario usuario1 = new Usuario("Alice Silva", "U001");
        Usuario usuario2 = new Usuario("Bruno Costa", "U002");

        biblioteca.cadastrarUsuario(usuario1);
        biblioteca.cadastrarUsuario(usuario2);

        System.out.println("=== ESTADO INICIAL DO ACERVO ===");
        biblioteca.imprimirAcervo();

        System.out.println("=== REALIZANDO EMPRÉSTIMOS ===");
        biblioteca.realizarEmprestimo("978-0451524935", "U001");
        biblioteca.realizarEmprestimo("978-0618640157", "U002");
        
        System.out.println("\n=== ACERVO APÓS EMPRÉSTIMOS ===");
        biblioteca.imprimirAcervo();

        System.out.println("=== TENTATIVA DE EMPRÉSTIMO INVÁLIDA (LIVRO JÁ EMPRESTADO) ===");
        biblioteca.realizarEmprestimo("978-0451524935", "U002");

        System.out.println("\n=== REALIZANDO DEVOLUÇÃO ===");
        biblioteca.realizarDevolucao("978-0451524935");

        System.out.println("\n=== ACERVO APÓS DEVOLUÇÃO ===");
        biblioteca.imprimirAcervo();
    }
}