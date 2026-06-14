package com.example.NotificaBot.consumer;

// import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import com.example.NotificaBot.dto.NotificacaoDTO;
import com.example.NotificaBot.enums.StatusEnum;
// import com.rabbitmq.client.Channel;
import com.example.NotificaBot.service.NotificacaoService;


@Component
public class NotificaConsumer {

    private final NotificacaoService service;

    public NotificaConsumer(NotificacaoService notificacaoService) {
        this.service = notificacaoService;
    }

    @RabbitListener(queues = "${app.rabbitmq.queue}", concurrency = "3-5")
    public void Listener(NotificacaoDTO dto) {
        try {
            Thread.sleep(3000);
            
            if(dto.mensagem().contains("error")) throw new RuntimeException("erro na mensagem");
            
            service.atualizarBanco(dto.id(), StatusEnum.ENVIADO);

        }catch (InterruptedException e) {
            // serve para avisar o Java (e o Spring) que aquela Thread foi interrompida, preservando o estado de parada do sistema.
            Thread.currentThread().interrupt();
            System.out.println(e.getMessage());

        }catch (Exception e) {
            service.atualizarBanco(dto.id(), StatusEnum.FALHOU);
            System.out.println(e.getMessage());
        }
    }
}
