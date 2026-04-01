package com.destinodev.estudantes;

import com.destinodev.estudantes.model.Estudante;
import com.destinodev.estudantes.repository.RepositorioEstudantes;
import com.destinodev.estudantes.ui.Menu;

public class Main {
    public static void main(String[] args) {
        RepositorioEstudantes repo = new RepositorioEstudantes();

        // Dados de exemplo para teste rapido
        repo.salvar(new Estudante(repo.gerarMatricula(), "Ana Silva",
            "ana@email.com", new double[]{8.0, 7.5, 9.0, 8.5}));
        repo.salvar(new Estudante(repo.gerarMatricula(), "Carlos Souza",
            "carlos@email.com", new double[]{4.0, 5.5, 6.0, 4.5}));
        repo.salvar(new Estudante(repo.gerarMatricula(), "Maria Oliveira",
            "maria@email.com", new double[]{9.5, 10.0, 9.0, 9.5}));
        repo.salvar(new Estudante(repo.gerarMatricula(), "Joao Costa",
            "joao@email.com", new double[]{5.0, 4.5, 3.0, 6.0}));

        System.out.println("Sistema iniciado com " + repo.total() + " estudantes de exemplo.");
        new Menu(repo).iniciar();
    }
}
