package com.destinodev.estudantes.repository;

import com.destinodev.estudantes.exception.EstudanteException;
import com.destinodev.estudantes.model.Estudante;
import java.util.*;

public class RepositorioEstudantes implements Repositorio<Estudante> {
    private final Map<String, Estudante> estudantes = new LinkedHashMap<>();
    private int contadorMatricula = 1;

    public String gerarMatricula() {
        return String.format("EST-%04d", contadorMatricula++);
    }

    @Override
    public void salvar(Estudante estudante) {
        if (estudantes.containsKey(estudante.getMatricula()))
            throw new EstudanteException("Matricula ja cadastrada: " + estudante.getMatricula());
        estudantes.put(estudante.getMatricula(), estudante);
    }

    @Override
    public Optional<Estudante> buscarPorId(String matricula) {
        return Optional.ofNullable(estudantes.get(matricula));
    }

    @Override
    public List<Estudante> listarTodos() {
        return new ArrayList<>(estudantes.values());
    }

    @Override
    public void atualizar(Estudante estudante) {
        if (!estudantes.containsKey(estudante.getMatricula()))
            throw new EstudanteException("Estudante nao encontrado: " + estudante.getMatricula());
        estudantes.put(estudante.getMatricula(), estudante);
    }

    @Override
    public boolean remover(String matricula) {
        return estudantes.remove(matricula) != null;
    }

    public int total() { return estudantes.size(); }
}
