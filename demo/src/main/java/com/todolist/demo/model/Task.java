package com.todolist.demo.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Entity //O Spring identifica que é uma tabela de Banco de dados (importa jakarta)
@Data //Lombok cria automaticamente os Getters, Setters e ToString;

//Classe que representa a tabela do Banco de Dados!
public class Task {

    @Id //Obrigatório em Banco de dados/tabelas
    @GeneratedValue(strategy =  GenerationType.IDENTITY) //Id gerado automaticamente e progressivament (1,2,3,4... etc);
    private long id;

    //Implentação de validação do título, não pode estar vazio
    @NotBlank(message = "O título é obrigatório")
    @Size(min=3, message = "O título deve ter ao menos 3 caracteres")
    private String titulo;
    //private String descricao;
    private boolean concluida;

}
