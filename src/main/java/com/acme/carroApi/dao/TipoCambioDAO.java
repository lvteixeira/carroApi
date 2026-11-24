package com.acme.carroApi.dao;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCambioEnum;
import com.acme.carroApi.dto.TipoCambioDTO;
import com.acme.carroApi.entidade.TipoCambio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoCambioDAO extends JpaRepository<TipoCambio, TipoCambioEnum> {
    @Query("SELECT new com.acme.carroApi.dto.TipoCambioDTO(tcb.id, tcb.situacao) FROM TipoCambio tcb "+
    "WHERE tcb.situacao IS NOT NULL "+
    "AND tcb.situacao = :situacao")
    List<TipoCambioDTO> listarTiposCambioPorSituacao(@Param("situacao") SituacaoEnum situacao);

    @Query("SELECT tcb FROM TipoCambio tcb "+
    "WHERE tcb.situacao IS NOT NULL "+
    "AND tcb.id = :id "+
    "AND tcb.situacao = :situacao")
    TipoCambio buscarTpCambioPorIdPorSituacao(@Param("id") TipoCambioEnum id,
                                              @Param("situacao") SituacaoEnum situacao);
}
