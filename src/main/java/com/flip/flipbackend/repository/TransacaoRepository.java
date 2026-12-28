package com.flip.flipbackend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flip.flipbackend.entity.Transacao;

public interface TransacaoRepository extends JpaRepository<Transacao, UUID> {

}
