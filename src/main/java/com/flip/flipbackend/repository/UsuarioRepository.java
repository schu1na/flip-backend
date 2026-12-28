package com.flip.flipbackend.repository;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flip.flipbackend.entity.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, UUID> {

    public Optional<Usuario> findByEmail(String email);
}
