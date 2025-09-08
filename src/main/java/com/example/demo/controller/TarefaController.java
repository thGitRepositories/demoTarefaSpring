package com.example.demo.controller;

import java.net.URI;
import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import com.example.demo.entity.Tarefa;

import com.example.demo.repositories.TarefaRepository;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {


    private final TarefaRepository repository;


    public TarefaController(TarefaRepository tarefaRepository) {
        this.repository = tarefaRepository;
    }

    @GetMapping

    public List<Tarefa> findAll() {
        return repository.findAll();
    }

    @GetMapping("/{id}")

    public ResponseEntity<Tarefa> findById(@PathVariable long id) {
        return repository.findById(id)
                .map(record -> ResponseEntity.ok().body(record))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping

    public ResponseEntity<Tarefa> create(@RequestBody Tarefa tarefa) {
        Tarefa savedTarefa = repository.save(tarefa);


        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(savedTarefa.getId())
                .toUri();


        return ResponseEntity.created(location).body(savedTarefa);
    }

    @PutMapping("/{id}")

    public ResponseEntity<Tarefa> update(@PathVariable long id,  @RequestBody Tarefa tarefa) {
        return repository.findById(id).map(record -> {
            // CORRIGIDO: Usando os setters corretos da entidade Tarefa
            record.setName(tarefa.getName());
            record.setResponsavel(tarefa.getResponsavel());
            record.setDataEntrega(tarefa.getDataEntrega());

            Tarefa updated = repository.save(record);
            return ResponseEntity.ok().body(updated);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable long id) {
        Optional<Tarefa> tarefaOptional = repository.findById(id);

        if (tarefaOptional.isPresent()) {
            repository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}