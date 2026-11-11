package com.acme.carroApi.dto;

import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CorDTO {
    private CorEnum id;
    private String descricao;
    private SituacaoEnum situacao;

    public CorDTO(CorEnum cor, SituacaoEnum situacao) {
        this.id = cor;
        this.descricao = cor.getDescricao();
        this.situacao = situacao;
    }
}
