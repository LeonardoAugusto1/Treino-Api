package com.Leonardo.treino_api.excepition;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExepeptionHandler {

    public ResponseEntity<Map<String,String>> tratarErro(RuntimeException ex){
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erro, nao encontrado", ex.getMessage()));
    }
}
