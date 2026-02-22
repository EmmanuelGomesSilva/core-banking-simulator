package com.emmanuel.bancoapi.exception;


import com.emmanuel.bancoapi.dto.ErrorCampo;
import com.emmanuel.bancoapi.dto.ErrorResposta;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ClienteDuplicadoException.class)
    public ResponseEntity<ErrorResposta> handleDuplicado(ClienteDuplicadoException ex){
        ErrorResposta erro = ErrorResposta.conflito(ex.getMessage());
        return ResponseEntity.status(erro.status()).body(erro);
    }

    @ExceptionHandler(ClienteNaoEncontradoException.class)
    public ResponseEntity<ErrorResposta> handleNaoEncontrado(ClienteNaoEncontradoException ex){
        ErrorResposta erro = ErrorResposta.naoEncontrado(ex.getMessage());
;       return ResponseEntity.status(erro.status()).body(erro);
    }

    @ExceptionHandler(ContaNaoEncontradaException.class)
    public ResponseEntity<ErrorResposta> handleNaoEncontrada(ContaNaoEncontradaException ex){
        ErrorResposta error = ErrorResposta.naoEncontrado(ex.getMessage());
        return ResponseEntity.status(error.status()).body(error);
    }

    @ExceptionHandler(InvalidBalanceException.class)
    public ResponseEntity<ErrorResposta> handleInvaliBalance(InvalidBalanceException ex){
        ErrorResposta  erro = ErrorResposta.respostaPadrao(ex.getMessage());
        return ResponseEntity.status(erro.status()).body(erro);
    }

    @ExceptionHandler(SaldoInsuficienteException.class)
    public ResponseEntity<ErrorResposta> handleSaldoInsuficiente(SaldoInsuficienteException ex){
        ErrorResposta erro = ErrorResposta.respostaPadrao(ex.getMessage());
        return ResponseEntity.status(erro.status()).body(erro);
    }

    @ExceptionHandler(RegraDeNegocioException.class)
    public ResponseEntity<ErrorResposta> handleRegraDeNegocio(RegraDeNegocioException ex){
        ErrorResposta erro = ErrorResposta.respostaPadrao(ex.getMessage());
        return ResponseEntity.status(erro.status()).body(erro);
    }

    @ExceptionHandler(TransacaoNaoEncontradaException.class)
    public ResponseEntity<ErrorResposta> handleTransacaoNaoEncontrada(TransacaoNaoEncontradaException ex){
        ErrorResposta error = ErrorResposta.naoEncontrado(ex.getMessage());
        return ResponseEntity.status(error.status()).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResposta> hanldleValidacao(MethodArgumentNotValidException ex){
        List<ErrorCampo> erros = new ArrayList<>();
        for (FieldError fieldError : ex.getBindingResult().getFieldErrors()){
            erros.add(new ErrorCampo(
                    fieldError.getField(),
                    fieldError.getDefaultMessage()
            ));
        }

        ErrorResposta resposta = new ErrorResposta(
                HttpStatus.BAD_REQUEST.value(), "Erro de validação", erros
        );

        return ResponseEntity.badRequest().body(resposta);
    }
}
