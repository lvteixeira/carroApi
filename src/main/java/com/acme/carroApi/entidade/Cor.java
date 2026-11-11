package com.acme.carroApi.entidade;

import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "COR", schema = "CARRO")
public class Cor {
    @Id
    @Enumerated(EnumType.STRING)
    private CorEnum id;

    @Column(name="INDIC_ATIVO")
    @Enumerated(EnumType.STRING)
    private SituacaoEnum situacao;
}
