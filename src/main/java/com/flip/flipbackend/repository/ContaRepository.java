package com.flip.flipbackend.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flip.flipbackend.entity.Conta;

public interface ContaRepository extends JpaRepository<Conta, UUID> {

}
