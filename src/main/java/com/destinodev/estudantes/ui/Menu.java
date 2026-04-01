package com.destinodev.estudantes.ui;

import com.destinodev.estudantes.exception.EstudanteException;
import com.destinodev.estudantes.model.Estudante;
import com.destinodev.estudantes.repository.RepositorioEstudantes;
import java.util.*;

public class Menu {
    private final RepositorioEstudantes repo;
    private final Scanner sc;

    public Menu(RepositorioEstudantes repo) {
        this.repo = repo;
        this.sc = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE ESTUDANTES ===");
            System.out.println("1. Cadastrar  | 2. Listar  | 3. Buscar");
            System.out.println("4. Atualizar  | 5. Remover | 6. Relatorio | 0. Sair");
            opcao = lerInt("Escolha: ");
            switch (opcao) {
                case 1 -> cadastrar();
                case 2 -> listar();
                case 3 -> buscar();
                case 4 -> atualizar();
                case 5 -> remover();
                case 6 -> relatorio();
                case 0 -> System.out.println("Ate logo!");
                default -> System.out.println("Opcao invalida!");
            }
        } while (opcao != 0);
        sc.close();
    }

    private void cadastrar() {
        System.out.println("--- CADASTRAR ---");
        System.out.print("Nome: ");
        String nome = sc.nextLine();
        System.out.print("Email: ");
        String email = sc.nextLine();
        int qtd = lerInt("Quantidade de notas: ");
        double[] notas = new double[qtd];
        for (int i = 0; i < qtd; i++) notas[i] = lerDouble("Nota " + (i + 1) + ": ");

        try {
            String mat = repo.gerarMatricula();
            repo.salvar(new Estudante(mat, nome, email, notas));
            System.out.println("Cadastrado com matricula: " + mat);
        } catch (EstudanteException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void listar() {
        List<Estudante> lista = repo.listarTodos();
        if (lista.isEmpty()) { System.out.println("Nenhum estudante cadastrado."); return; }
        System.out.println("--- LISTA ---");
        lista.forEach(System.out::println);
    }

    private void buscar() {
        System.out.print("Matricula: ");
        repo.buscarPorId(sc.nextLine()).ifPresentOrElse(
            System.out::println,
            () -> System.out.println("Estudante nao encontrado.")
        );
    }

    private void atualizar() {
        System.out.print("Matricula: ");
        String mat = sc.nextLine();
        repo.buscarPorId(mat).ifPresentOrElse(e -> {
            System.out.print("Novo nome (Enter para manter '" + e.getNome() + "'): ");
            String nome = sc.nextLine();
            if (!nome.isBlank()) e.setNome(nome);
            System.out.print("Novo email (Enter para manter): ");
            String email = sc.nextLine();
            if (!email.isBlank()) e.setEmail(email);
            repo.atualizar(e);
            System.out.println("Atualizado: " + e);
        }, () -> System.out.println("Nao encontrado."));
    }

    private void remover() {
        System.out.print("Matricula para remover: ");
        System.out.println(repo.remover(sc.nextLine()) ? "Removido com sucesso." : "Nao encontrado.");
    }

    private void relatorio() {
        List<Estudante> lista = repo.listarTodos();
        if (lista.isEmpty()) { System.out.println("Sem dados."); return; }
        long aprovados = lista.stream().filter(e -> e.getSituacao().equals("Aprovado")).count();
        double mediaGeral = lista.stream().mapToDouble(Estudante::calcularMedia).average().orElse(0);
        System.out.println("\n=== RELATORIO DA TURMA ===");
        System.out.println("Total de estudantes: " + lista.size());
        System.out.printf("Aprovados: %d (%.1f%%)%n", aprovados, aprovados * 100.0 / lista.size());
        System.out.printf("Reprovados: %d%n", lista.size() - aprovados);
        System.out.printf("Media geral: %.2f%n", mediaGeral);
    }

    private int lerInt(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Integer.parseInt(sc.nextLine()); }
            catch (NumberFormatException e) { System.out.println("Digite um numero valido."); }
        }
    }

    private double lerDouble(String prompt) {
        while (true) {
            try { System.out.print(prompt); return Double.parseDouble(sc.nextLine().replace(",", ".")); }
            catch (NumberFormatException e) { System.out.println("Numero invalido."); }
        }
    }
}
