package com.example.NotificaBot.dto;

import java.util.UUID;

import com.example.NotificaBot.enums.StatusEnum;
import com.example.NotificaBot.enums.TipoEnum;

public record NotificacaoDTO(
    UUID id,
    String destino,
    String mensagem,
    TipoEnum tipo,
    StatusEnum status
) {} 
