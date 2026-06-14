package com.example.NotificaBot;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Value;

import com.example.NotificaBot.domain.NotificacaoModel;
import com.example.NotificaBot.dto.NotificaControllerDTO;
import com.example.NotificaBot.enums.StatusEnum;
import com.example.NotificaBot.enums.TipoEnum;
import com.example.NotificaBot.repository.NotificaRepository;
import com.example.NotificaBot.service.NotificacaoService;


@ExtendWith(MockitoExtension.class)
public class NotificacaoServiceTeste {

    @Mock
    private NotificaRepository repository;

    @Mock
    private RabbitTemplate template;

    @InjectMocks
    private NotificacaoService service;

    @Value("${app.rabbitmq.exchange}")
    private String EXCHANGE;

    @Value("${app.rabbitmq.routing-key}")
    private String ROUTING_KEY;

    private NotificaControllerDTO dto;

    private NotificacaoModel modelSalvo;

    private UUID idSimulado;

    @BeforeEach
    void setUp() {
        dto = new NotificaControllerDTO("teste@email", "ola mundo", TipoEnum.EMAIL);
        
        idSimulado = UUID.randomUUID();
        modelSalvo = new NotificacaoModel();
        modelSalvo.setId(idSimulado);
        modelSalvo.setMensagem(dto.mensagem());
        modelSalvo.setDestino(dto.destino());
        modelSalvo.setTipo(dto.tipo());
        modelSalvo.setStatus(StatusEnum.PENDENTE);
    }
    
    @Test
    @DisplayName("Deve salvar a notificação no banco")
    void DeveEnviarParaBancoDeDadosComSucesso() {
        
        // Quando o repository salvar, apenas devolve a própria model
        when(repository.save(any(NotificacaoModel.class))).thenReturn(modelSalvo);
        
        service.producer(dto);
        
        //verifica se salvo no banco
        verify(repository, times(1)).save(any(NotificacaoModel.class));
    }

    @Test
    @DisplayName("Deve atualizar o status feito pelo consumer para status de enviado")
    void DeveAtualizarStatusComSucesso() {
        // when(repository.save(any(NotificacaoModel.class))).thenReturn(modelSalvo);
        when(repository.findById(idSimulado)).thenReturn(Optional.of(modelSalvo));

        service.atualizarBanco(idSimulado, StatusEnum.ENVIADO);

        assertEquals(StatusEnum.ENVIADO, modelSalvo.getStatus());
        verify(repository, times(1)).save(modelSalvo);
    }

}
