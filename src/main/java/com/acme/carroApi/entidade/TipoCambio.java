package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCambioEnum;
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
@Table(name = "TP_CMB", schema = "CARRO")
public class TipoCambio {
    @Id
    @Enumerated(EnumType.STRING)
    private TipoCambioEnum id;

    @Column(name = "INDIC_ATIVO")
    @Enumerated(EnumType.STRING)
    private SituacaoEnum situacao;
}
