package com.todolist.demo.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

//Importante para maior segurança, não expões detalhes do código para o usuário!

@RestControllerAdvice //Utilizado para responder aos erros no controller;
public class ExceptionTask {
    //Captura os erros de validação (@Valid);
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> tratarValidacao(MethodArgumentNotValidException ex){
        Map <String, String> erros = new HashMap<>();
        
        //Obtemos o nome do campo e a mensagem "default" definida na entity (Task);
        ex.getBindingResult().getAllErrors().forEach((error) -> {
            String nomeCampo = ((FieldError) error).getField();
            String mensagemError = error.getDefaultMessage();
            erros.put(nomeCampo, mensagemError);
        });
        return ResponseEntity.badRequest().body(erros);
    }
}
