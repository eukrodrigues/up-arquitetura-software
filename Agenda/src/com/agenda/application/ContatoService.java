package com.agenda.application;

import com.agenda.domain.Contato;
import com.agenda.domain.ContatoFactory;
import com.agenda.domain.ContatoFilter;
import com.agenda.infraestructure.ContatoRepository;

import java.util.List;
import java.util.stream.Collectors;

public class ContatoService {
    private final ContatoRepository repository;
    private final ContatoFactory factory;

    public ContatoService(ContatoRepository repository, ContatoFactory factory) {
        this.repository = repository;
        this.factory = factory;
    }

    public Contato criarContato(String nome, String telefone, String email, boolean favorito){
        Contato c = factory.criar(nome, telefone, email, favorito);
        return repository.salvar(c);
    }

    public List<Contato> listarContatos(ContatoFilter filtro){
        List<Contato> all = repository.findAll();
        if (filtro == null || filtro.isEmpty()) return all;
        return all.stream().filter(filtro::matches).collect(Collectors.toList());
    }
}
