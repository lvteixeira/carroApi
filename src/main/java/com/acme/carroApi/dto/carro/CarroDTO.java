package com.acme.carroApi.dto.carro;

import com.acme.carroApi.constante.AfirmacaoEnum;
import com.acme.carroApi.constante.CidadeUfEnum;
import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.FabricanteEnum;
import com.acme.carroApi.constante.TipoCambioEnum;
import com.acme.carroApi.constante.TipoCarroceriaEnum;
import com.acme.carroApi.constante.TipoCombustivelEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CarroDTO {
    private Long id;
    private String modelo;
    private FabricanteEnum fabricante;
    private Integer ano;
    private CorEnum cor;
    private Integer qtdPortas;
    private Integer km;
    private CidadeUfEnum cidadeUf;
    private TipoCambioEnum tpCambio;
    private TipoCarroceriaEnum tpCarroceria;
    private TipoCombustivelEnum tpCombustivel;
    private AfirmacaoEnum pgtoLicenca;
    private AfirmacaoEnum pgtoIpva;
    private AfirmacaoEnum venda;
    private Double valorAnuncio;

    public CarroDTO(Long id, String modelo, FabricanteEnum fabricante,
                    Integer ano, CorEnum cor, Integer qtdPortas,
                    Integer km, CidadeUfEnum cidadeUf, TipoCambioEnum tpCambio,
                    TipoCarroceriaEnum tpCarroceria, TipoCombustivelEnum tpCombustivel,
                    AfirmacaoEnum pgtoLicenca, AfirmacaoEnum pgtoIpva, AfirmacaoEnum venda,
                    Double valorAnuncio) {
        this.id = id;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.ano = ano;
        this.cor = cor;
        this.qtdPortas = qtdPortas;
        this.km = km;
        this.cidadeUf = cidadeUf;
        this.tpCambio = tpCambio;
        this.tpCarroceria = tpCarroceria;
        this.tpCombustivel = tpCombustivel;
        this.pgtoLicenca = pgtoLicenca;
        this.pgtoIpva = pgtoIpva;
        this.venda = venda;
        this.valorAnuncio = valorAnuncio;
    }
}