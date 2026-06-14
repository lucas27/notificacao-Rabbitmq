package com.example.NotificaBot.controller;


import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.http.HttpStatus;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.NotificaBot.domain.NotificacaoModel;
import com.example.NotificaBot.dto.NotificaControllerDTO;
import com.example.NotificaBot.enums.StatusEnum;
import com.example.NotificaBot.service.NotificacaoService;

import io.swagger.v3.oas.annotations.Operation;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
public class NotificacaoController {
    
    private final NotificacaoService service;

    NotificacaoController(NotificacaoService notificacaoService) {
        this.service = notificacaoService;
    }

    @PostMapping("/producer")
    @Operation(summary = "enviar para producer", description = "manda para o producer e vai direto para direct exchange")
    public ResponseEntity<String> enviarParaProducer(@RequestBody NotificaControllerDTO mensagem) {
        try {
            service.producer(mensagem);
            return ResponseEntity.status(HttpStatus.ACCEPTED).body("mensagem " + StatusEnum.PENDENTE);
        }catch(RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("não foi possivel enviar para producer");
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "deletar registro", description = "serve para deletar um dos registros pelo id")
    public ResponseEntity<String> deletarResgistroDB(@PathVariable UUID id) {
        try {
            service.deletarRegistro(id);
            return ResponseEntity.status(HttpStatus.OK).body("dados deletados com sucesso");
        }catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    @GetMapping("/registros")
    @Operation(summary = "pegar todos os registros do banco de dados", description = "pega todos os registros criados no banco de dados")
    public List<NotificacaoModel> PegarRegistros() {
        return service.retornarTodosRegistros();
    }
    
    @GetMapping("/ultimo")
    @Operation(summary = "pegar apenas o ultimo registro", description = "usando o Derived Query Methods do jpa para retornar o ultimo registro")
    public Optional<NotificacaoModel> ultimoRegistro() {
        return service.retornarUltimoRegistro();
    }
}
