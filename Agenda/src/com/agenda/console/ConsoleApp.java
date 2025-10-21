package com.agenda.console;

import com.agenda.application.ContatoService;
import com.agenda.domain.Contato;
import com.agenda.domain.ContatoFactory;
import com.agenda.domain.ContatoFilter;
import com.agenda.infraestructure.ContatoRepository;

import java.util.List;
import java.util.Scanner;

public class ConsoleApp {
    private final Scanner in = new Scanner(System.in);
    private final ContatoService service;

    public ConsoleApp(ContatoService service) { this.service = service; }

    public static void main(String[] args) {
        ContatoRepository repo = new ContatoRepository();
        ContatoService service = new ContatoService(repo, new ContatoFactory());
        criarContatoDefault(service);
        new ConsoleApp(service).loop();
    }

    private static void criarContatoDefault(ContatoService s) {
        try {
            s.criarContato("Ana Beatriz", "41900000001", "ana@teste.com", true);
            s.criarContato("Bruno Silva", "41988880002", "bruno@teste.com", false);
            s.criarContato("Carla Andrade", "41977770003", "carla@teste.com", false);
        } catch (Exception ignored) {
            System.out.println("Deu ruim");
        }
    }

    private void loop() {
        while (true) {
            System.out.println("=== Agenda de Contatos ===");
                    System.out.println("1- Novo contato");
            System.out.println("2- Listar contatos");
            System.out.println("3- Buscar/Filtrar");
            System.out.println("4- Editar contato");
            System.out.println("5- Excluir contato");
            System.out.println("6- Favoritar/Desfavoritar");
            System.out.println("0- Sair");
            System.out.print("Escolha: ");
            String op = in.nextLine().trim();
            switch (op) {
                case "1": criar(); break;
                case "2": listar(); break;
                case "3": buscar(); break;
                case "4": System.out.println("Implementar"); break;
                case "5": System.out.println("Implementar"); break;
                case "6": System.out.println("Implementar"); break;
                case "0": System.out.println("Até mais!"); return;
                default: System.out.println("Opção inválida.");
            }
        }
    }

    private void criar(){
        try {
            System.out.print("Nome: ");
            String nome = in.nextLine();

            System.out.print("Telefone: ");
            String telefone = in.nextLine();

            System.out.print("E-mail: ");
            String email = in.nextLine();

            System.out.print("Favorito? (S/N) ");
            boolean favorito = in.nextLine().trim().toUpperCase().startsWith("S");

            Contato c = service.criarContato(nome, telefone, email, favorito);
            System.out.println("Criado: " + c.getId());
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar(){
        List<Contato> contatos = service.listarContatos(null);
        System.out.println(contatos);
    }

    private void buscar(){
        System.out.print("Nome a ser buscado: ");
        String nome = in.nextLine();

        System.out.print("Telefone a ser buscado: ");
        String telefone = in.nextLine();

        System.out.print("E-mail a ser buscado: ");
        String email = in.nextLine();

        System.out.print("Somente favoritos? (S/N): ");
        boolean favorito = in.nextLine().trim().toUpperCase().startsWith("S");

        ContatoFilter filtro = new ContatoFilter(nome, telefone, email, favorito);
        List<Contato> contatos = service.listarContatos(filtro);
        if (contatos.isEmpty())
            System.out.println("Nenhum contato encontrado.");
        else
            System.out.println(contatos);
    }
}
