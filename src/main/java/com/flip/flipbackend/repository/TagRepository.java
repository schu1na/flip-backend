package com.flip.flipbackend.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flip.flipbackend.entity.Tag;

public interface TagRepository extends JpaRepository<Tag, UUID> {

    public Optional<List<Tag>> findByUsuario(UUID idUsuario);
}
