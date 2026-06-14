package com.example.NotificaBot.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.NotificaBot.domain.NotificacaoModel;

public interface NotificaRepository extends JpaRepository<NotificacaoModel, UUID>{
    Optional<NotificacaoModel> findFirstByOrderByDataTentativaDesc();
    
} 
