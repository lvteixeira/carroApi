package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum AfirmacaoEnum {
    S("SIM"),
    N("NAO");

    private final String descricao;

    AfirmacaoEnum(String descricao) {
        this.descricao = descricao;
    }
}
