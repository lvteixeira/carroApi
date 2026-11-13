package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum CidadeUfEnum {
    SP("SÃO PAULO"),
    RJ("RIO DE JANEIRO");

    private final String descricao;

    CidadeUfEnum(String descricao) {
        this.descricao = descricao;
    }
}
