package com.acme.carroApi.exception;

import com.acme.carroApi.constante.ErroEnum;
import com.acme.carroApi.dto.ErroDTO;
import jakarta.validation.ValidationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CarroApiException.class)
    public ResponseEntity<ErroDTO> handleCarroApi(CarroApiException ex) {
        return ResponseEntity
                .status(499)
                .body(new ErroDTO(ex.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroDTO> handleJakartaValidationEx(MethodArgumentNotValidException ex) {
        String erroValidacao = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(item -> item.getDefaultMessage())
                .collect(Collectors.joining("\n"));

        ErroDTO erroDTO = new ErroDTO();
        erroDTO.setCodigo(ErroEnum.ERR_VALIDACAO_PAYLOAD.getCodigo());
        erroDTO.setDescricao(ErroEnum.ERR_VALIDACAO_PAYLOAD.getDescricao()+"\n"+erroValidacao);
        erroDTO.setStatus("ERRO");

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(erroDTO);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroDTO> handleGenericEx(Exception ex) {
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErroDTO(ErroEnum.ERR_GENERICO.name()));
    }
}
