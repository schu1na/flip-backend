package com.flip.flipbackend.exception;

import java.net.URI;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{

    private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(RecursoNaoEncontradoException.class)
    public ProblemDetail handleRecursoNaoEncontrado(RecursoNaoEncontradoException e) {
        
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.NOT_FOUND,
            e.getMessage()
        );
        problem.setTitle("Recurso não encontrado");
        problem.setType(URI.create("https://flip.dev/erros/recurso-nao-encontrado"));

        return problem;
    }

    @ExceptionHandler(RegraDeNegocioVioladaException.class)
    public ProblemDetail handleRegraDeNegocioViolada(RegraDeNegocioVioladaException e) {
        
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.UNPROCESSABLE_CONTENT,
            e.getMessage()
        );
        problem.setTitle("Regra de negócio violada");
        problem.setType(URI.create("https://flip.dev/erros/regra-de-negocio-violada"));

        return problem;
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        Map<String, String> erros = ex.getBindingResult().getFieldErrors().stream()
            .collect(Collectors.toMap(
                FieldError::getField,
                error -> error.getDefaultMessage() != null ? error.getDefaultMessage() : "Campo inválido",
                (msg1, msg2) -> msg1 + "; " + msg2
            ));
        
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            "Um ou mais campos estão inválidos. Faça o preenchimento correto e tente novamente."
        );
        problem.setTitle("Campos inválidos");
        problem.setType(URI.create("https://flip.dev/erros/campos-invalidos"));
        problem.setProperty("erros", erros);

        return handleExceptionInternal(ex, problem, headers, HttpStatus.BAD_REQUEST, request);
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail handleGenericException(Exception e) {

        logger.error("Erro inesperado: ", e);
        
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(
            HttpStatus.INTERNAL_SERVER_ERROR,
            "Ocorreu um erro inesperado. Por favor, tente novamente mais tarde."
        );
        problem.setTitle("Erro interno do servidor");
        problem.setType(URI.create("https://flip.dev/erros/erro-interno-do-servidor"));

        return problem;
    }
}
