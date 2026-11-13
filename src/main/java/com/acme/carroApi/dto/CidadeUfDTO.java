package com.acme.carroApi.dto;

import com.acme.carroApi.constante.CidadeUfEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CidadeUfDTO {
    private CidadeUfEnum id;
    private String descricao;
    private SituacaoEnum situacao;

    public CidadeUfDTO(CidadeUfEnum cidadeUf, SituacaoEnum situacao) {
        this.id = cidadeUf;
        this.descricao = cidadeUf.getDescricao();
        this.situacao = situacao;
    }
}
