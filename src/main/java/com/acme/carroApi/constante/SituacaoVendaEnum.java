package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum SituacaoVendaEnum {
    EAA("EM ANDAMENTO"),
    VSS("VENDA CONCLUIDA COM SUCESSO"),
    VCC("VENDA CANCELADA");

    private final String descricao;

    SituacaoVendaEnum(String descricao) {
        this.descricao = descricao;
    }
}
