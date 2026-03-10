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

import com.gerenciandoTarefas.entities.ItemExecucao;
import com.gerenciandoTarefas.service.ItemExecucaoService;

@RestController
@RequestMapping ("/itemExecucao")
public class ItemExecucaoController {

	@Autowired
    private ItemExecucaoService itemExecucaoService;

    public ItemExecucaoController(ItemExecucaoService itemExecucaoServiceService) {
        this.itemExecucaoService = itemExecucaoServiceService;
    }
    
    
    @GetMapping("/{id}")
    public ResponseEntity<ItemExecucao> buscarItemExecucaoId(@PathVariable Long id) {
        ItemExecucao itemExecucao = itemExecucaoService.buscarItemExecucaosPorId(id);
        if (itemExecucao != null) {
            return ResponseEntity.ok(itemExecucao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    
    @GetMapping("/")
    public ResponseEntity<List<ItemExecucao>> buscarTodosItemExecucao() {
        List<ItemExecucao> itemExecucaoServices = itemExecucaoService.buscarTodosItemExecucaos();
        return ResponseEntity.ok(itemExecucaoServices);
    }

 
    @PostMapping("/")
    public ResponseEntity<ItemExecucao> salvaProduto(@RequestBody ItemExecucao itemExecucaos) {
        ItemExecucao saveItemExecucaos = itemExecucaoService.salvarItemExecucaos(itemExecucaos);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveItemExecucaos);
    }
    
 
    @PutMapping("/{id}")
    public ResponseEntity<ItemExecucao> alteraProdutos(@PathVariable Long id, @RequestBody ItemExecucao itemExecucao) {
        ItemExecucao atualizaItemExecucao = itemExecucaoService.atualizarItemExecucao(id, itemExecucao);
        if (atualizaItemExecucao != null) {
            return ResponseEntity.ok(atualizaItemExecucao); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
    
 
    @DeleteMapping("/{id}")
    public ResponseEntity<ItemExecucao> apagaItemExecucao(@PathVariable Long id) {
        boolean apagaItemExecucao = itemExecucaoService.apagarItemExecucao(id);
        if (apagaItemExecucao) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).build(); 
        } else {
            return ResponseEntity.notFound().build(); 
        }
    }
}
