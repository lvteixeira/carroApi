package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum ErroEnum {
    REG_CAR_INVLD("", "Carro inválido");

    private final String codigo;
    private final String descricao;

    ErroEnum(String codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }
}
