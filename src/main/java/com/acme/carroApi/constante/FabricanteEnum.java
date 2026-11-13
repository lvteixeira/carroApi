package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum FabricanteEnum {
    FIA("FIAT"),
    WKS("VOLKSWAGEN");

    private final String descricao;

    FabricanteEnum(String descricao) {
        this.descricao = descricao;
    }
}
