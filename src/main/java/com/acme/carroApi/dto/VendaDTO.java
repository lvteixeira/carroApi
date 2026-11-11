package com.acme.carroApi.dto;

import com.acme.carroApi.constante.SituacaoVendaEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class VendaDTO {
    private Long id;
    private Long idVendedor;
    private Long idComprador;
    private SituacaoVendaEnum situacao;

    public VendaDTO(Long id, Long vendedor, Long comprador, SituacaoVendaEnum situacao) {
        this.id = id;
        this.idVendedor = vendedor;
        this.idComprador = comprador;
        this.situacao = situacao;
    }
}
