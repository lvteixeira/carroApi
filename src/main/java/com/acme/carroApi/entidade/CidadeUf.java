package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.CidadeUfEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "CIDADE_UF", schema = "CARRO")
public class CidadeUf {
    @Id
    @Enumerated(EnumType.STRING)
    private CidadeUfEnum id;

    @Column(name = "INDIC_ATIVO")
    @Enumerated(EnumType.STRING)
    private SituacaoEnum situacao;
}
