package com.example.demomvc.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demomvc.entity.Tarefa;
import com.example.demomvc.service.TarefaService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService service; // Usa o Service da Aula 4

    @GetMapping("/cadastro")
    public String cadastro(Tarefa tarefa) {
        return "tarefa/cadastro";
    }

    @GetMapping("/lista")
    public String listar(ModelMap model) {
        model.addAttribute("tarefas", service.buscaTodos()); // Busca do banco
        return "tarefa/lista";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid Tarefa tarefa, BindingResult result, RedirectAttributes attr) {
        // Se houver erro de validação (ex: nome vazio), volta pro cadastro e mostra erro
        if (result.hasErrors()) {
            return "tarefa/cadastro";
        }
        
        service.salvar(tarefa);
        attr.addFlashAttribute("success", "Tarefa salva com sucesso."); // Mensagem verde
        return "redirect:/tarefas/lista";
    }

    @GetMapping("/editar/{id}")
    public String preEditar(@PathVariable("id") Long id, ModelMap model) {
        model.addAttribute("tarefa", service.buscarPorId(id)); // Carrega dados para editar
        return "tarefa/cadastro";
    }

    @PostMapping("/editar")
    public String editar(@Valid Tarefa tarefa, BindingResult result, RedirectAttributes attr) {
        if (result.hasErrors()) {
            return "tarefa/cadastro";
        }
        service.editar(tarefa);
        attr.addFlashAttribute("success", "Tarefa atualizada com sucesso.");
        return "redirect:/tarefas/lista";
    }

    @GetMapping("/excluir/{id}")
    public String excluir(@PathVariable("id") Long id, RedirectAttributes attr) {
        service.excluir(id);
        attr.addFlashAttribute("success", "Tarefa excluída com sucesso.");
        return "redirect:/tarefas/lista";
   
    }
}