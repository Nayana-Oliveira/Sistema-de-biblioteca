package com.biblioteca.service;

import com.biblioteca.model.Livro;
import com.biblioteca.model.Usuario;
import com.biblioteca.model.Emprestimo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Biblioteca {
    private List<Livro> acervo;
    private List<Usuario> usuarios;
    private List<Emprestimo> emprestimosAtivos;

    public Biblioteca() {
        this.acervo = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.emprestimosAtivos = new ArrayList<>();
    }

    public void adicionarLivro(Livro livro) {
        acervo.add(livro);
    }

    public void removerLivro(String isbn) {
        acervo.removeIf(livro -> livro.getIsbn().equals(isbn));
    }

    public Optional<Livro> buscarLivroPorIsbn(String isbn) {
        return acervo.stream()
                .filter(livro -> livro.getIsbn().equals(isbn))
                .findFirst();
    }

    public void cadastrarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public Optional<Usuario> buscarUsuarioPorId(String idUsuario) {
        return usuarios.stream()
                .filter(usuario -> usuario.getIdUsuario().equals(idUsuario))
                .findFirst();
    }

    public boolean realizarEmprestimo(String isbn, String idUsuario) {
        Optional<Livro> livroOpt = buscarLivroPorIsbn(isbn);
        Optional<Usuario> usuarioOpt = buscarUsuarioPorId(idUsuario);

        if (livroOpt.isPresent() && usuarioOpt.isPresent()) {
            Livro livro = livroOpt.get();
            if (livro.isDisponivel()) {
                Usuario usuario = usuarioOpt.get();
                Emprestimo emprestimo = new Emprestimo(livro, usuario, LocalDate.now());
                emprestimosAtivos.add(emprestimo);
                livro.setDisponivel(false);
                System.out.println("Empréstimo realizado com sucesso para: " + usuario.getNome());
                return true;
            } else {
                System.out.println("Erro: Livro não está disponível.");
                return false;
            }
        }
        System.out.println("Erro: Livro ou Usuário não encontrado.");
        return false;
    }

    public boolean realizarDevolucao(String isbn) {
        Optional<Emprestimo> emprestimoOpt = emprestimosAtivos.stream()
                .filter(e -> e.getLivro().getIsbn().equals(isbn) && e.getDataDevolucao() == null)
                .findFirst();

        if (emprestimoOpt.isPresent()) {
            Emprestimo emprestimo = emprestimoOpt.get();
            emprestimo.setDataDevolucao(LocalDate.now());
            emprestimo.getLivro().setDisponivel(true);
            emprestimosAtivos.remove(emprestimo);
            System.out.println("Devolução realizada com sucesso para o livro: " + emprestimo.getLivro().getTitulo());
            return true;
        }
        System.out.println("Erro: Empréstimo ativo não encontrado para este ISBN.");
        return false;
    }

    public void imprimirAcervo() {
        System.out.println("\n--- Acervo da Biblioteca ---");
        if (acervo.isEmpty()) {
            System.out.println("Acervo vazio.");
        }
        for (Livro livro : acervo) {
            System.out.println(livro);
        }
        System.out.println("----------------------------\n");
    }
}