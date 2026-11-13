package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCarroceriaEnum;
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
@Table(name = "TP_CARCERIA", schema = "CARRO")
public class TipoCarroceria {
    @Id
    @Enumerated(EnumType.STRING)
    private TipoCarroceriaEnum id;

    @Column(name = "INDIC_ATIVO")
    @Enumerated(EnumType.STRING)
    private SituacaoEnum situacao;
}
