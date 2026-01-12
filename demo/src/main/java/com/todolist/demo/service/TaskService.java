package com.todolist.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todolist.demo.model.Task;
import com.todolist.demo.repository.TaskRepository;

@Service //Indica que é uma camada de serviço
public class TaskService {
    //Todas as regras devem ser movidas para esse arquivo, não devem estar no controller.
    @Autowired
    private TaskRepository repository;

    //Lista todas as tarefas
    public List<Task> listarTodas(){
        return repository.findAll();
    }

    public Task salvar(Task task){
        //podemos inserir as regras de valiação, por exemplo, impedir que o título esteja vazio.
        return repository.save(task);
    }

    public void deletar(Long id){
        repository.deleteById(id);
    }

    public Task alternarConclusao(Long id){
        Task task = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Tarefa não encontrada"));
        task.setConcluida(!task.isConcluida());
        return repository.save(task);
    }

}
