package com.pltva.catalogo.clientes.application.exception;

import jakarta.servlet.http.HttpServletRequest;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class RestExceptionHandlerTest {

    private static final String PATH = "/api/v1/clientes";
    private static final String MSG_CAMPOS_INVALIDOS = "Campos inválidos";
    private static final String MSG_DUPLICADO = "Já existe um cliente com o documento informado";

    @Mock
    private MessageSource messageSource;

    @Mock
    private HttpServletRequest request;

    @Mock
    private MethodArgumentNotValidException exception;

    @InjectMocks
    private RestExceptionHandler handler;

    @Test
    void shouldReturnBadRequestErroResponseWhenArgumentIsNotValid() {
        when(request.getRequestURI()).thenReturn(PATH);
        when(exception.getFieldErrors()).thenReturn(List.of());

        var response = handler.handlerArgumentNotValid(exception, request);

        assertEquals(HttpStatus.BAD_REQUEST.value(), response.getStatus());
        assertEquals(HttpStatus.BAD_REQUEST.getReasonPhrase(), response.getError());
        assertEquals(MSG_CAMPOS_INVALIDOS, response.getMessage());
        assertEquals(PATH, response.getPath());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void shouldMapEachFieldErrorWithMessageSourceWhenArgumentIsNotValid() {
        var locale = LocaleContextHolder.getLocale();
        var erroNome = new FieldError("cliente", "nome", "default");
        var erroTelefone = new FieldError("cliente", "telefone", "default");
        when(request.getRequestURI()).thenReturn(PATH);
        when(exception.getFieldErrors()).thenReturn(List.of(erroNome, erroTelefone));
        when(messageSource.getMessage(erroNome, locale)).thenReturn("Nome é obrigatório");
        when(messageSource.getMessage(erroTelefone, locale)).thenReturn("Telefone inválido");

        var response = handler.handlerArgumentNotValid(exception, request);

        var fieldErrors = response.getFieldErrors();
        assertEquals(2, fieldErrors.size());
        assertEquals("nome", fieldErrors.get(0).getCampo());
        assertEquals("Nome é obrigatório", fieldErrors.get(0).getMensagem());
        assertEquals("telefone", fieldErrors.get(1).getCampo());
        assertEquals("Telefone inválido", fieldErrors.get(1).getMensagem());
        verify(messageSource).getMessage(erroNome, locale);
        verify(messageSource).getMessage(erroTelefone, locale);
    }

    @Test
    void shouldReturnEmptyFieldErrorsWhenArgumentHasNoFieldErrors() {
        when(request.getRequestURI()).thenReturn(PATH);
        when(exception.getFieldErrors()).thenReturn(List.of());

        var response = handler.handlerArgumentNotValid(exception, request);

        assertTrue(response.getFieldErrors().isEmpty());
        verifyNoInteractions(messageSource);
    }

    @Test
    void shouldReturnConflictResponseEntityWhenRecursoDuplicado() {
        when(request.getRequestURI()).thenReturn(PATH);
        var excecao = new RecursoDuplicadoException(MSG_DUPLICADO);

        ResponseEntity<ErroResponse> response = handler.handleResourceDuplicate(excecao, request);

        assertEquals(HttpStatus.CONFLICT, response.getStatusCode());
        var body = response.getBody();
        assertNotNull(body);
        assertEquals(HttpStatus.CONFLICT.value(), body.getStatus());
        assertEquals(HttpStatus.CONFLICT.getReasonPhrase(), body.getError());
        assertEquals(MSG_DUPLICADO, body.getMessage());
        assertEquals(PATH, body.getPath());
    }
}