package com.acme.carroApi.dto;

import com.acme.carroApi.constante.FabricanteEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class FabricanteDTO {
    private FabricanteEnum id;
    private String descricao;
    private SituacaoEnum situacao;

    public FabricanteDTO(FabricanteEnum fabricante, SituacaoEnum situacao) {
        this.id = fabricante;
        this.descricao = fabricante.getDescricao();
        this.situacao = situacao;
    }
}
