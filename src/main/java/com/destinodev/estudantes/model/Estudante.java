package com.destinodev.estudantes.model;

import com.destinodev.estudantes.exception.EstudanteException;
import java.util.Arrays;

public class Estudante {
    private final String matricula;
    private String nome;
    private String email;
    private double[] notas;

    public Estudante(String matricula, String nome, String email, double[] notas) {
        validarNome(nome);
        validarNotas(notas);
        this.matricula = matricula;
        this.nome = nome;
        this.email = email;
        this.notas = Arrays.copyOf(notas, notas.length);
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank())
            throw new EstudanteException("Nome nao pode ser vazio.");
    }

    private void validarNotas(double[] notas) {
        if (notas == null || notas.length == 0)
            throw new EstudanteException("Estudante precisa ter pelo menos uma nota.");
        for (double nota : notas)
            if (nota < 0 || nota > 10)
                throw new EstudanteException("Nota invalida: " + nota);
    }

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) soma += nota;
        return soma / notas.length;
    }

    public String getSituacao() {
        return calcularMedia() >= 6.0 ? "Aprovado" : "Reprovado";
    }

    public String getMatricula() { return matricula; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public double[] getNotas() { return Arrays.copyOf(notas, notas.length); }

    public void setNome(String nome) { validarNome(nome); this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setNotas(double[] notas) { validarNotas(notas); this.notas = Arrays.copyOf(notas, notas.length); }

    @Override
    public String toString() {
        return String.format("[%s] %s | Email: %s | Media: %.1f | Situacao: %s",
            matricula, nome, email, calcularMedia(), getSituacao());
    }
}
