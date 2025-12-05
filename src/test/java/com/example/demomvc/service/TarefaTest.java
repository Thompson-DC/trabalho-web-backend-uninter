package com.example.demomvc.service;

import java.time.LocalDate;
import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demomvc.entity.Tarefa;

@SpringBootTest // Carrega o contexto do Spring para testar
@TestMethodOrder(OrderAnnotation.class) // Permite definir a ordem dos testes
class TarefaTest {

    @Autowired
    private TarefaService service; // Injeta o serviço que vamos testar

    @Test
    @Order(1)
    public void insere() {
        System.out.println("--- Teste 1: Inserir ---");
        Tarefa tarefa = new Tarefa();
        tarefa.setNome("Estudar para a prova");
        tarefa.setDataEntrega(LocalDate.of(2025, 12, 20));
        tarefa.setResponsavel("Aluno Teste");
        
        service.salvar(tarefa);
        // Se não der erro, passou
    }

    @Test
    @Order(2)
    public void pesquisaPeloId() {
        System.out.println("--- Teste 2: Pesquisar ---");
        // Supondo que o teste 1 criou o ID 1
        Tarefa tarefa = service.buscarPorId(1L);
        System.out.println("Tarefa encontrada: " + tarefa);
    }

    @Test
    @Order(3)
    public void atualiza() {
        System.out.println("--- Teste 3: Atualizar ---");
        Tarefa tarefa = service.buscarPorId(1L);
        if (tarefa != null) {
            tarefa.setNome("Estudar para a prova - Revisão");
            service.editar(tarefa);
            System.out.println("Tarefa atualizada: " + tarefa.getNome());
        }
    }

    @Test
    @Order(4)
    public void remove() {
        System.out.println("--- Teste 4: Remover ---");
        Tarefa tarefa = service.buscarPorId(1L);
        if (tarefa != null) {
            service.excluir(tarefa.getId());
            System.out.println("Tarefa removida.");
        }
    }
}