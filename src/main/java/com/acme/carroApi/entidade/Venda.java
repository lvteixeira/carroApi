package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.SituacaoVendaEnum;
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
@Table(name = "VENDA", schema = "CARRO")
public class Venda {
    @Id
    @SequenceGenerator(name = "generator", sequenceName = "SEQ_VENDA", schema = "CARRO", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "generator")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "VENDEDOR")
    private Cliente vendedor;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "COMPRADOR")
    private Cliente comprador;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CARRO")
    private Carro carro;

    @Column(name = "SITUACAO")
    @Enumerated(EnumType.STRING)
    private SituacaoVendaEnum situacao;
}
