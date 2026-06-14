package com.example.NotificaBot.dto;

import com.example.NotificaBot.enums.TipoEnum;

public record NotificaControllerDTO(
    String destino,
    String mensagem,
    TipoEnum tipo
) {} 
