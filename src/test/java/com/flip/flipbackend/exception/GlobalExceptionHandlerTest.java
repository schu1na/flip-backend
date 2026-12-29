package com.flip.flipbackend.exception;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@WebMvcTest(controllers = GlobalExceptionHandlerTest.DummyController.class)
@Import({GlobalExceptionHandler.class, GlobalExceptionHandlerTest.DummyController.class})
class GlobalExceptionHandlerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void deveRetornarProblemDetailEmRecursoNaoEncontrado() throws Exception {
        mockMvc.perform(get("/test/recurso-nao-encontrado"))
            .andExpect(status().isNotFound())
            .andExpect(content().contentType("application/problem+json"))
            .andExpect(jsonPath("$.type").value("https://flip.dev/erros/recurso-nao-encontrado"))
            .andExpect(jsonPath("$.title").value("Recurso não encontrado"))
            .andExpect(jsonPath("$.status").value(404))
            .andExpect(jsonPath("$.detail").value("Conta não encontrada"));
    }

    @Test
    void deveRetornarErrosPorCampoEmValidacao() throws Exception {
        mockMvc.perform(post("/test/campos-invalidos")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                    { "nome": "" }
                    """))
            .andExpect(status().isBadRequest())
            .andExpect(content().contentType("application/problem+json"))
            .andExpect(jsonPath("$.type").value("https://flip.dev/erros/campos-invalidos"))
            .andExpect(jsonPath("$.title").value("Campos inválidos"))
            .andExpect(jsonPath("$.status").value(400))
            .andExpect(jsonPath("$.erros.nome").exists());
    }

    @Test
    void deveRetornarRuntimeExceptionComMensagemGenerica() throws Exception {
        mockMvc.perform(get("/test/runtime-exception"))
            .andExpect(status().isInternalServerError())
            .andExpect(content().contentType("application/problem+json"))
            .andExpect(jsonPath("$.detail").value("Ocorreu um erro inesperado. Por favor, tente novamente mais tarde."));
    }

    record DummyRequest(@NotBlank(message = "Nome é obrigatório") String nome) {}

    @RestController
    static class DummyController {

        @GetMapping("/test/recurso-nao-encontrado")
        void notFound() {
            throw new RecursoNaoEncontradoException("Conta não encontrada");
        }
        

        @GetMapping("/test/runtime-exception")
        void runtimeException() {
            throw new RuntimeException("Mensagem com informações sensíveis que não deve ser exposta ao cliente.");
        }

        @PostMapping("/test/campos-invalidos")
        void validate(@Valid @RequestBody DummyRequest request) {}
    }
}
