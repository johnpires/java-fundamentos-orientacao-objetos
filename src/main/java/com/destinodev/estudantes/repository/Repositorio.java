package com.destinodev.estudantes.repository;

import java.util.List;
import java.util.Optional;

public interface Repositorio<T> {
    void salvar(T entidade);
    Optional<T> buscarPorId(String id);
    List<T> listarTodos();
    void atualizar(T entidade);
    boolean remover(String id);
}
