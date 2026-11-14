package com.acme.carroApi.dto.carro;

import com.acme.carroApi.constante.CidadeUfEnum;
import com.acme.carroApi.constante.FabricanteEnum;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CarroGridDTO {
    private Long id;
    private String modelo;
    private FabricanteEnum fabricante;
    private Integer ano;
    private CidadeUfEnum cidadeUf;
    private Double valorAnuncio;

    public CarroGridDTO(Long id, String modelo, FabricanteEnum fabricante,
                        Integer ano, CidadeUfEnum cidadeUf, Double valorAnuncio) {
        this.id = id;
        this.modelo = modelo;
        this.fabricante = fabricante;
        this.ano = ano;
        this.cidadeUf = cidadeUf;
        this.valorAnuncio = valorAnuncio;
    }
}
