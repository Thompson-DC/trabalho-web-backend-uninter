package com.example.demomvc.entity;

import java.time.LocalDate;
import org.springframework.format.annotation.DateTimeFormat;
import jakarta.persistence.*;

@SuppressWarnings("serial") // Boa prática para classes Serializable
@Entity
@Table(name = "tarefas")
public class Tarefa extends AbstractEntity<Long> { // Herda de AbstractEntity

    // O ID já vem da classe pai, não precisa declarar aqui

    @Column(name = "nome", nullable = false, unique = true, length = 60)
    private String nome;

    @Column(name = "data_entrega", nullable = false, columnDefinition = "DATE")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate dataEntrega;

    @Column(name = "responsavel", nullable = false, length = 60)
    private String responsavel;

    // Getters e Setters (apenas dos campos desta classe)
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public LocalDate getDataEntrega() {
        return dataEntrega;
    }
    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }
    public String getResponsavel() {
        return responsavel;
    }
    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
}