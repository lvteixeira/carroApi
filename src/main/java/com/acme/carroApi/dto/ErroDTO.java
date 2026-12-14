package com.acme.carroApi.dto;

import com.acme.carroApi.constante.ErroEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ErroDTO {
    private String status;
    private Integer codigo;
    private String descricao;

    public ErroDTO(String status, Integer codigo, String descricao) {
        this.status = status;
        this.codigo = codigo;
        this.descricao = descricao;
    }

    public ErroDTO(String message) {
        ErroEnum e = ErroEnum.valueOf(message);
        this.status = "ERRO";
        this.codigo = e.getCodigo();
        this.descricao = e.getDescricao();
    }

    public ErroDTO(String message, String erroValidacao) {
        ErroEnum e = ErroEnum.valueOf(message);
        this.status = "ERRO";
        this.codigo = e.getCodigo();
        this.descricao = e.getDescricao()+"\n"+erroValidacao;
    }
}
