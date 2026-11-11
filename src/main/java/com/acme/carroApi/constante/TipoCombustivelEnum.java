package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum TipoCombustivelEnum {
    GAS("GASOLINA"),
    FLX("FLEX");

    private final String descricao;

    TipoCombustivelEnum(String descricao) {
        this.descricao = descricao;
    }
}
