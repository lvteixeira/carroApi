package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCarroceriaEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class TipoCarroceriaDTO {
    private TipoCarroceriaEnum id;
    private String descricao;
    private SituacaoEnum situacao;

    public TipoCarroceriaDTO(TipoCarroceriaEnum tpCarroceria, SituacaoEnum situacao) {
        this.id = tpCarroceria;
        this.descricao = tpCarroceria.getDescricao();
        this.situacao = situacao;
    }
}
