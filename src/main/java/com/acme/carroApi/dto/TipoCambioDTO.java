package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCambioEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TipoCambioDTO {
    private TipoCambioEnum id;
    private String descricao;
    private SituacaoEnum situacao;

    public TipoCambioDTO(TipoCambioEnum tpCambio, SituacaoEnum situacao) {
        this.id = tpCambio;
        this.descricao = tpCambio.getDescricao();
        this.situacao = situacao;
    }
}
