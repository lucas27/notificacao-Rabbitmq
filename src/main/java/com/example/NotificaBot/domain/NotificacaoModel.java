package com.example.NotificaBot.domain;

import java.util.UUID;

import org.hibernate.annotations.CreationTimestamp;
// import org.springframework.data.annotation.CreatedDate;

// import org.springframework.data.annotation.CreatedDate;

import com.example.NotificaBot.enums.StatusEnum;
import com.example.NotificaBot.enums.TipoEnum;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "notificacao")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NotificacaoModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID id;

    private String destino;
    
    @Enumerated(EnumType.STRING)
    private TipoEnum tipo;

    private String mensagem;

    @Enumerated(EnumType.STRING)
    private StatusEnum status;
    
    @Column(nullable = false)
    @CreationTimestamp
    private LocalDateTime dataTentativa;

}
