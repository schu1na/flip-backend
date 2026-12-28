package com.flip.flipbackend.config;

import java.util.List;
import java.util.Optional;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import com.flip.flipbackend.entity.Tag;
import com.flip.flipbackend.entity.Usuario;
import com.flip.flipbackend.repository.TagRepository;
import com.flip.flipbackend.repository.UsuarioRepository;

@Component
@Profile("dev")
public class AmbienteDesenvolvimento implements CommandLineRunner{

    private final UsuarioRepository usuarioRepository;
    private final TagRepository tagRepository;

    public AmbienteDesenvolvimento(UsuarioRepository usuarioRepository, TagRepository tagRepository) {
        this.usuarioRepository = usuarioRepository;
        this.tagRepository = tagRepository;
    }


    @Override
    public void run(String... args) throws Exception {
        
        Optional<Usuario> usuarioDesenvolvimento = usuarioRepository.findByEmail("flipDev@flip.com");

        if(usuarioDesenvolvimento.isEmpty()){
            Usuario usuario = new Usuario();
            usuario.setNome("Flip Dev");
            usuario.setEmail("flipDev@flip.com");
            usuario.setSenha("flipDev123");
            usuarioRepository.save(usuario);
        }

        Optional<List<Tag>> tagsUsuarioDesenvolvimento = tagRepository.findByUsuario(usuarioDesenvolvimento.get().getId());

        if(tagsUsuarioDesenvolvimento.isEmpty()){
            Tag tag1 = new Tag();
            tag1.setNome("Alimentacao");
            tag1.setDescricao("Alimentacao");
            tag1.setCor("#FF0000");
            tag1.setUsuario(usuarioDesenvolvimento.get());
            tagRepository.save(tag1);

            Tag tag2 = new Tag();
            tag2.setNome("Transporte");
            tag2.setDescricao("Transporte");
            tag2.setCor("#00FF00");
            tag2.setUsuario(usuarioDesenvolvimento.get());
            tagRepository.save(tag2);

            Tag tag3 = new Tag();
            tag3.setNome("Saude");
            tag3.setDescricao("Saude");
            tag3.setCor("#0000FF");
            tag3.setUsuario(usuarioDesenvolvimento.get());
            tagRepository.save(tag3);
        }
    }

}
