package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum SituacaoEnum {
    A("ATIVO"),
    I("INATIVO");

    private final String descricao;

    SituacaoEnum(String descricao) {
        this.descricao = descricao;
    }
}
