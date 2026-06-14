package com.example.NotificaBot.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.amqp.rabbit.core.RabbitTemplate;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
// import org.springframework.amqp.core.Message;
// import org.springframework.amqp.core.MessageDeliveryMode;
// import org.springframework.amqp.core.MessageProperties;
import org.springframework.stereotype.Service;

import com.example.NotificaBot.domain.NotificacaoModel;
import com.example.NotificaBot.dto.NotificaControllerDTO;
import com.example.NotificaBot.enums.StatusEnum;
import com.example.NotificaBot.repository.NotificaRepository;

// import tools.jackson.databind.ObjectMapper;

@Service
public class NotificacaoService {
    
    // @Autowired
    private final RabbitTemplate rabbitTemplate;

    // @Autowired
    // private final ObjectMapper objectMapper;
    
    private final NotificaRepository repository;

    // public NotificacaoService(RabbitTemplate rabbitTemplate, ObjectMapper objectMapper, NotificaRepository notificaRepository) {
    //     this.rabbitTemplate = rabbitTemplate;
    //     this.objectMapper = objectMapper;
        
    // }
    
    public NotificacaoService(RabbitTemplate rabbitTemplate, NotificaRepository repository) {
        this.rabbitTemplate = rabbitTemplate;
        this.repository = repository;
    }

    @Value("${app.rabbitmq.exchange}")
    private String EXCHANGE;

    @Value("${app.rabbitmq.routing-key}")
    private String ROUTING_KEY;

    public void producer(NotificaControllerDTO dto) {
        NotificacaoModel model = new NotificacaoModel();

        model.setDestino(dto.destino());
        model.setMensagem(dto.mensagem());
        model.setTipo(dto.tipo());
        model.setStatus(StatusEnum.PENDENTE);

        NotificacaoModel modeloSalvo = repository.save(model);

        // NotificaControllerDTO novoDto = new NotificaControllerDTO(
        //     modeloSalvo.getId(),
        //     modeloSalvo.getDestino(),
        //     modeloSalvo.getMensagem(),
        //     modeloSalvo.getTipo(),
        //     modeloSalvo.getStatus()
        // );

        // byte[] payload = objectMapper.writeValueAsBytes(novoDto);
        // MessageProperties props = new MessageProperties();
        // props.setContentType(MessageProperties.CONTENT_TYPE_JSON);
        // props.setDeliveryMode(MessageDeliveryMode.PERSISTENT);

        // Message message = new Message(payload, props);
        // rabbitTemplate.convertAndSend(EXCHANGE, ROUTING_KEY, message);
        rabbitTemplate.convertAndSend(EXCHANGE, ROUTING_KEY, modeloSalvo);
    }

    public void atualizarBanco(UUID id, StatusEnum status) {
        NotificacaoModel model = repository.findById(id).orElseThrow(() -> new RuntimeException("id não encontrado"));

        model.setStatus(status);

        repository.save(model);
    }

    public void deletarRegistro(UUID id) {
        if(!repository.existsById(id)) {
            throw new RuntimeException("Não foi possível deletar: ID " + id + ", não encontrado no banco.");
        }
        this.repository.deleteById(id);
        System.out.println("Registro do id: " + id + "\ndeletado com sucesso do banco.");
    }

    public List<NotificacaoModel> retornarTodosRegistros() {
        return repository.findAll();
    }

    public Optional<NotificacaoModel> retornarUltimoRegistro() {
        return repository.findFirstByOrderByDataTentativaDesc();
    }
}
