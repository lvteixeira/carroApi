package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.AfirmacaoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "CARRO", schema = "CARRO")
public class Carro {
    @Id
    @SequenceGenerator(name = "generator", sequenceName = "SEQ_CARRO", schema = "CARRO", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "generator")
    private Long id;

    @Column(name = "MODELO")
    private String modelo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ANUNCIANTE")
    private Cliente anunciante;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "FABRICANTE")
    private Fabricante fabricante;

    @Column(name = "ANO")
    private Integer ano;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COR")
    private Cor cor;

    @Column(name = "QTD_PORTAS")
    private Integer qtdPortas;

    @Column(name = "KM")
    private Integer km;

    @Column(name = "PLACA")
    private String placa;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CIDADE_UF")
    private CidadeUf cidadeUf;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TP_CMB")
    private TipoCambio tpCambio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TP_CARCERIA")
    private TipoCarroceria tpCarroceria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "TP_CMBSTV")
    private TipoCombustivel tpCombustivel;

    @Column(name = "INDIC_LICENCA")
    @Enumerated(EnumType.STRING)
    private AfirmacaoEnum pgtoLicenca;

    @Column(name = "INDIC_PGTO_IPVA")
    @Enumerated(EnumType.STRING)
    private AfirmacaoEnum pgtoIpva;

    @Column(name = "INDIC_ANUNCIO_VENDA")
    @Enumerated(EnumType.STRING)
    private AfirmacaoEnum venda;

    @Column(name = "VALOR_ANUNCIO")
    private Double valorAnuncio;
}
