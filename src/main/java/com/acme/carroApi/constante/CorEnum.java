package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum CorEnum {
    AZL("AZUL");

    private final String descricao;

    CorEnum(String descricao) {
        this.descricao = descricao;
    }
}
