package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ClienteDTO {
    private Long id;
    private String nome;
    private Long telefone;
    private String endereco;
    private SituacaoEnum situacao;
    private String documento;

    public ClienteDTO(Long id, String nome, Long telefone,
                      String endereco, SituacaoEnum situacao,
                      String documento
                      ) {
        this.id = id;
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.situacao = situacao;
        this.documento = documento;
    }
}
