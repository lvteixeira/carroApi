package com.acme.carroApi.dao;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCombustivelEnum;
import com.acme.carroApi.dto.TipoCombustivelDTO;
import com.acme.carroApi.entidade.TipoCombustivel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoCombustivelDAO extends JpaRepository<TipoCombustivel, TipoCombustivelEnum> {
    @Query("SELECT new com.acme.carroApi.dto.TipoCombustivelDTO(tc.id, tc.situacao) FROM TipoCombustivel tc "+
    "WHERE tc.situacao IS NOT NULL "+
    "AND tc.situacao = :situacao")
    List<TipoCombustivelDTO> listarTiposCombustivelPorSituacao(SituacaoEnum situacao);

    @Query("SELECT tc FROM TipoCombustivel tc "+
    "WHERE tc.situacao IS NOT NULL "+
    "AND tc.id = :id "+
    "AND tc.situacao = :situacao")
    TipoCombustivel buscarTpCombustivelPorIdPorSituacao(@Param("id") TipoCombustivelEnum id,
                                                        @Param("situacao") SituacaoEnum situacao);
}
