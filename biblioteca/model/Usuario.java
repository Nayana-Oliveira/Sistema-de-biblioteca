package com.biblioteca.model;

public class Usuario {
    private String nome;
    private String idUsuario;

    public Usuario(String nome, String idUsuario) {
        this.nome = nome;
        this.idUsuario = idUsuario;
    }

    public String getNome() {
        return nome;
    }

    public String getIdUsuario() {
        return idUsuario;
    }

    @Override
    public String toString() {
        return "Usuario [Nome=" + nome + ", ID=" + idUsuario + "]";
    }
}