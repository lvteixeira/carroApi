package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum TipoCambioEnum {
    A("AUTOMATICO"),
    M("MANUAL");

    private final String descricao;

    TipoCambioEnum(String descricao) {
        this.descricao = descricao;
    }
}
