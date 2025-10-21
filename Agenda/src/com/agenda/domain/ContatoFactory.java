package com.agenda.domain;

import java.util.UUID;

public class ContatoFactory {
    private final String MSG_ERRO_NOME = "Nome é obrigatório";
    private final String MSG_ERRO_TELEFONE = "Telefone é obrigatório";
    private final String MSG_ERRO_EMAIL = "E-mail é obrigatório";
    private final String MSG_ERRO_EMAIL_INVALIDO = "E-mail inválido";

    public Contato criar(String nome, String telefone, String email, boolean favorito){
        if (nome == null || nome.trim().isEmpty()) throw new IllegalArgumentException(MSG_ERRO_NOME);
        if (telefone == null || telefone.trim().isEmpty()) throw new IllegalArgumentException(MSG_ERRO_TELEFONE);
        if (email == null || email.trim().isEmpty()) throw new IllegalArgumentException(MSG_ERRO_EMAIL);
        if (!email.contains("@")) throw new IllegalArgumentException(MSG_ERRO_EMAIL_INVALIDO);

        return new Contato(UUID.randomUUID(), nome, telefone, email, favorito);
    }
}
