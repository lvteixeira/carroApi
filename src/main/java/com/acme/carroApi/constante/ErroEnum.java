package com.acme.carroApi.constante;

import lombok.Getter;

@Getter
public enum ErroEnum {
    ERR_GENERICO(001, "Erro inseperado, contate o administrador do sistema."),
    ERR_VALIDACAO_PAYLOAD(002, "Erro ao validar propriedades do corpo da requisição."),
    REG_INVLD(100, "ID de registro inválido."),
    ERR_CLIENTE_INVALIDO(101, "ID de cliente inválido."),
    ERR_FABRICANTE_INVALIDO(102, "ID de fabricante inválido."),
    ERR_COR_INVALIDO(103, "ID de cor inválido."),
    ERR_CDD_UF_INVALIDO(103, "ID de cidade/uf inválido."),
    ERR_TP_CAMBIO_INVALIDO(104, "ID de tipo de câmbio inválido."),
    ERR_TP_CARROCERIA_INVALIDO(105, "ID de tipo de carroceria inválido."),
    ERR_TP_CMBSTV_INVALIDO(106, "ID de tipo de combustível inválido."),
    ERR_CARRO_INVALIDO(107, "ID de carro inválido."),

    ERR_CARRO_JA_CADASTRADO(1000, "Carro já cadastrado.");


    private final Integer codigo;
    private final String descricao;

    ErroEnum(Integer codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }
}
