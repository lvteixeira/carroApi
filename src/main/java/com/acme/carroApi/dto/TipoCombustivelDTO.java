package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCombustivelEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TipoCombustivelDTO {
    private TipoCombustivelEnum id;
    private String descricao;
    private SituacaoEnum situacao;

    public TipoCombustivelDTO(TipoCombustivelEnum tpCombustivel, SituacaoEnum situacao) {
        this.id = tpCombustivel;
        this.descricao = tpCombustivel.getDescricao();
        this.situacao = situacao;
    }
}
