package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.SituacaoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "CLIENTE", schema = "CARRO")
public class Cliente {
    @Id
    @SequenceGenerator(name = "generator", sequenceName = "SEQ_CLIENTE", schema = "CARRO", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.AUTO, generator = "generator")
    private Long id;

    @Column(name = "NOME")
    private String nome;

    @Column(name = "TELEFONE")
    private Long telefone;

    @Column(name = "ENDERECO")
    private String endereco;

    @Column(name = "INDIC_ATIVO")
    @Enumerated(EnumType.STRING)
    private SituacaoEnum situacao;

    @Column(name = "DOCUMENTO")
    private String documento;
}
