package com.example.demo.entity;

import java.time.LocalDate;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;



@Entity
public class Tarefa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "name", nullable = false, length = 100)
    private String name;


    @Column(nullable = false, length = 100)
    private String responsavel;


    @Column(name = "data_entrega", nullable = false)
    private LocalDate dataEntrega;


    protected Tarefa() {
    }


    public Tarefa(String name, String responsavel, LocalDate dataEntrega) {
        this.name = name;
        this.responsavel = responsavel;
        this.dataEntrega = dataEntrega;
    }

    // --- Getters e Setters ---

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarefa tarefa = (Tarefa) o;
        return id != null && Objects.equals(id, tarefa.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }

    @Override
    public String toString() {
        return "Tarefa{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", responsavel='" + responsavel + '\'' +
                ", dataEntrega=" + dataEntrega +
                '}';
    }
}