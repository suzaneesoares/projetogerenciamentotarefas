package com.gerenciandoTarefas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerenciandoTarefas.entities.Tarefa;

public interface TarefaRepository extends JpaRepository<Tarefa, Long>{

}
