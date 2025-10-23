package com.agenda.domain;

import java.util.UUID;

public class Contato {
    private final UUID id;
    private String nome;
    private String telefone;
    private String email;
    private boolean favorito;


    public Contato(UUID id, String nome, String telefone, String email, boolean favorito) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.favorito = favorito;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean favorito) {
        this.favorito = favorito;
    }

    public UUID getId() {
        return id;
    }

    public String toString(){
        return "Nome: " + nome + " | Telefone: " + telefone + " | E-mail: " + email + "\n";
    }
}
