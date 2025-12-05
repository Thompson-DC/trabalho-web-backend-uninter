package com.example.demomvc.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.demomvc.entity.Tarefa;
import com.example.demomvc.service.TarefaService;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaRestController {

    @Autowired
    private TarefaService service;

    @GetMapping
    public ResponseEntity<List<Tarefa>> listarTodas() {
        List<Tarefa> tarefas = service.buscaTodos();
        return new ResponseEntity<>(tarefas, HttpStatus.OK);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> buscarPorId(@PathVariable Long id) {
        Tarefa tarefa = service.buscarPorId(id);
        
        if (tarefa != null) {
            return new ResponseEntity<>(tarefa, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<Tarefa> criarTarefa(@RequestBody Tarefa tarefa) {
        service.salvar(tarefa);
        return new ResponseEntity<>(tarefa, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        Tarefa tarefaExistente = service.buscarPorId(id);
        
        if (tarefaExistente != null) {
            tarefaExistente.setNome(tarefaAtualizada.getNome());
            tarefaExistente.setDataEntrega(tarefaAtualizada.getDataEntrega());
            tarefaExistente.setResponsavel(tarefaAtualizada.getResponsavel());
            
            service.editar(tarefaExistente);
            return new ResponseEntity<>(tarefaExistente, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        Tarefa tarefa = service.buscarPorId(id);
        
        if (tarefa != null) {
            service.excluir(id);
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}