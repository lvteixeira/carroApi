package com.acme.carroApi.dto;

import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CorDTO {
    private CorEnum cor;
    private String descricao;
    private SituacaoEnum situacao;

    public CorDTO(CorEnum cor, SituacaoEnum situacao) {
        this.cor = cor;
        this.descricao = cor.getDescricao();
        this.situacao = situacao;
    }
}
