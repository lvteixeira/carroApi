package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClienteDTO {
    private Long id;
    private SituacaoEnum situacao;
    private String cpf;
    private String cnpj;

    public ClienteDTO(Long id, SituacaoEnum situacao, String cpf, String cnpj) {
        this.id = id;
        this.situacao = situacao;
        this.cpf = cpf;
        this.cnpj = cnpj;
    }
}
