package com.agenda.domain;

public class ContatoFilter {
    private final String nome;
    private final String telefone;
    private final String email;
    private final boolean somenteFavorito;

    public ContatoFilter(String nome, String telefone, String email, boolean somenteFavorito) {
        this.nome = nome;
        this.telefone = telefone;
        this.email = email;
        this.somenteFavorito = somenteFavorito;
    }

    public boolean isEmpty(){
        return !somenteFavorito && nome == null && telefone == null && email == null;
    }

    public boolean matches(Contato c){
        if(somenteFavorito && !c.isFavorito()) return false;
        if(this.nome != null && !c.getNome().toLowerCase().contains(this.nome.toLowerCase())) return false;
        if(this.telefone != null && !c.getTelefone().contains(this.telefone)) return false;
        if(this.email != null && !c.getEmail().toLowerCase().contains(this.email.toLowerCase())) return false;

        return true;
    }
}
