package com.todolist.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.todolist.demo.model.Task;
import com.todolist.demo.service.TaskService;

import jakarta.validation.Valid;

@RestController //Define que esta é uma Classe de controller (uma API REST); Essencial!
@RequestMapping("/task") // define que o endereço base será "http://localhost:8080/task"
//Classe que representa as rotas/portas de entrada!
@CrossOrigin("*")//permite que o HTML acesso a API sem bloqueio (SpringBoot bloqueia por padrão)
public class TaskController {
    
    @Autowired //Injeta o repositório para podermos utilizar o banco de dados!
    private TaskService service;

    @GetMapping //Rota para listar todas as tarefas!
    //Criamos um objeto do tipo List para armazenar Task (tarefas);
    public List<Task> listar() {
        return service.listarTodas(); //Find all criado pelo Spring no "TaskRepository"
    }

    @PostMapping //Rota para criar uma nova tarefa (POST);
    public Task adicionar(@RequestBody @Valid Task task){
        return service.salvar(task);
    }

    @DeleteMapping("/{id}") // Rota para deletar uma tarefa pelo ID;
    public void deletar(@PathVariable Long id){
        service.deletar(id);
    }

    @PatchMapping("/{id}/concluida")
    public  Task concluir(@PathVariable Long id){
        return service.alternarConclusao(id);
    }
}
