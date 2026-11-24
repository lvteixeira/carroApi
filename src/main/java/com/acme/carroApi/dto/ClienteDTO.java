package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClienteDTO {
    private Long id;
    private SituacaoEnum situacao;
    private String documento;

    public ClienteDTO(Long id, SituacaoEnum situacao, String documento) {
        this.id = id;
        this.situacao = situacao;
        this.documento = documento;
    }
}
