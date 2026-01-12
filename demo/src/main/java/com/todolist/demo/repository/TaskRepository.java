package com.todolist.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.todolist.demo.model.Task;

//Classe com interfafce com o banco de dados (salvar, deletar, encontrar, etc)
public interface TaskRepository extends JpaRepository<Task,Long> {
    //Spring gera automaticamente o save(), findAll(), delete(), etc; Essa é uma das vantagens do Spring! 
}
