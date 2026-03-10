package com.gerenciandoTarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gerenciandoTarefas.entities.Tarefa;
import com.gerenciandoTarefas.repository.TarefaRepository;

@Service
public class TarefaService {

	final private TarefaRepository tarefaRepository;

	public TarefaService(TarefaRepository tarefaRepository) {
			this.tarefaRepository = tarefaRepository;
		}

	public List<Tarefa> buscarTodosTarefas() {
		return tarefaRepository.findAll();
	}

	public Tarefa buscarTarefasPorId(Long id) {
		Optional<Tarefa> hospede = tarefaRepository.findById(id);
		return hospede.orElse(null);
	}

	public Tarefa salvarTarefas(Tarefa atTarefa) {
		return tarefaRepository.save(atTarefa);
	}

	public Tarefa atualizarTarefa(Long id, Tarefa atTarefa) {
		Optional<Tarefa> exeTarefa = tarefaRepository.findById(id);
		if (exeTarefa.isPresent()) {
			atTarefa.setId(id);
			return tarefaRepository.save(atTarefa);
		} else {
			return null;
		}
	}

	public Boolean apagarTarefa(Long id) {
		Optional<Tarefa> exeTarefa = tarefaRepository.findById(id);
		if (exeTarefa.isPresent()) {
			tarefaRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
