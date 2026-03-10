package com.gerenciandoTarefas.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.gerenciandoTarefas.entities.ItemExecucao;
import com.gerenciandoTarefas.repository.ItemExecucaoRepository;

@Service
public class ItemExecucaoService {

	final private ItemExecucaoRepository itemExecucaoRepository;

	public ItemExecucaoService(ItemExecucaoRepository itemExecucaoRepository) {
			this.itemExecucaoRepository = itemExecucaoRepository;
		}

	public List<ItemExecucao> buscarTodosItemExecucaos() {
		return itemExecucaoRepository.findAll();
	}

	public ItemExecucao buscarItemExecucaosPorId(Long id) {
		Optional<ItemExecucao> hospede = itemExecucaoRepository.findById(id);
		return hospede.orElse(null);
	}

	public ItemExecucao salvarItemExecucaos(ItemExecucao atItemExecucao) {
		return itemExecucaoRepository.save(atItemExecucao);
	}

	public ItemExecucao atualizarItemExecucao(Long id, ItemExecucao atItemExecucao) {
		Optional<ItemExecucao> exeItemExecucao = itemExecucaoRepository.findById(id);
		if (exeItemExecucao.isPresent()) {
			atItemExecucao.setId(id);
			return itemExecucaoRepository.save(atItemExecucao);
		} else {
			return null;
		}
	}

	public Boolean apagarItemExecucao(Long id) {
		Optional<ItemExecucao> exeItemExecucao = itemExecucaoRepository.findById(id);
		if (exeItemExecucao.isPresent()) {
			itemExecucaoRepository.deleteById(id);
			return true;
		}
		return false;
	}

}
