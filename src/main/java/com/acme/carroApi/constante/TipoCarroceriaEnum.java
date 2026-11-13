package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum TipoCarroceriaEnum {
    HTC("HATCH"),
    SDN("SEDAN");

    private final String descricao;

    TipoCarroceriaEnum(String descricao) {
        this.descricao = descricao;
    }
}
