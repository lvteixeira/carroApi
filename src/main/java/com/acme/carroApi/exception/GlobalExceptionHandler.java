package com.acme.carroApi.exception;

import com.acme.carroApi.dto.ErroDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(CarroApiException.class)
    public ResponseEntity<ErroDTO> handleCarroApi(CarroApiException ex) {
        return ResponseEntity
                .status(499)
                .body(new ErroDTO(ex.getMessage()));
    }
}
