package com.acme.carroApi.dto.carro;

import com.acme.carroApi.constante.AfirmacaoEnum;
import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.TipoCambioEnum;
import com.acme.carroApi.constante.TipoCarroceriaEnum;
import com.acme.carroApi.constante.TipoCombustivelEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DetalheCarroDTO {
    private Long id;
    private CorEnum cor;
    private Integer qtdPortas;
    private Integer km;
    private TipoCambioEnum tpCambio;
    private TipoCarroceriaEnum tpCarroceria;
    private TipoCombustivelEnum tpCombustivel;
    private AfirmacaoEnum pgtoLicenca;
    private AfirmacaoEnum pgtoIpva;

    public DetalheCarroDTO(Long id, CorEnum cor, Integer qtdPortas,
                           Integer km, TipoCambioEnum tpCambio,
                           TipoCarroceriaEnum tpCarroceria,
                           TipoCombustivelEnum tpCombustivel,
                           AfirmacaoEnum pgtoLicenca,
                           AfirmacaoEnum pgtoIpva) {
        this.id = id;
        this.cor = cor;
        this.qtdPortas = qtdPortas;
        this.km = km;
        this.tpCambio = tpCambio;
        this.tpCarroceria = tpCarroceria;
        this.tpCombustivel = tpCombustivel;
        this.pgtoLicenca = pgtoLicenca;
        this.pgtoIpva = pgtoIpva;
    }
}
