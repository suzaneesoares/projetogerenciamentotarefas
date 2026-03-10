package com.gerenciandoTarefas.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerenciandoTarefas.entities.Tarefa;
import com.gerenciandoTarefas.service.TarefaService;

@RestController
@RequestMapping ("/tarefa")
public class TarefaController {

	@Autowired
    private TarefaService tarefaService;

    public TarefaController(TarefaService produtoService) {
        this.tarefaService = produtoService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarTarefaId(@PathVariable Long id) {
        Tarefa tarefa = tarefaService.buscarTarefasPorId(id);
        if (tarefa != null) {
            return ResponseEntity.ok(tarefa);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<Tarefa>> buscarTodosTarefa() {
        List<Tarefa> produtos = tarefaService.buscarTodosTarefas();
        return ResponseEntity.ok(produtos);
    }

 
    @PostMapping("/")
    public ResponseEntity<Tarefa> salvaProduto(@RequestBody Tarefa tarefas) {
        Tarefa saveTarefas = tarefaService.salvarTarefas(tarefas);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveTarefas);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> alteraProdutos(@PathVariable Long id, @RequestBody Tarefa tarefa) {
        Tarefa atualizaTarefa = tarefaService.atualizarTarefa(id, tarefa);
        if (atualizaTarefa != null) {
            return ResponseEntity.ok(atualizaTarefa); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<Tarefa> apagaTarefa(@PathVariable Long id) {
        boolean apagaTarefa = tarefaService.apagarTarefa(id);
        if (apagaTarefa) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}
