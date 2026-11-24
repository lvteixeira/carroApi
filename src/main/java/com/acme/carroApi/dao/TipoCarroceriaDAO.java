package com.acme.carroApi.dao;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.TipoCarroceriaEnum;
import com.acme.carroApi.dto.TipoCarroceriaDTO;
import com.acme.carroApi.entidade.TipoCarroceria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TipoCarroceriaDAO extends JpaRepository<TipoCarroceria, TipoCarroceriaEnum> {
    @Query("SELECT new com.acme.carroApi.dto.TipoCarroceriaDTO(tcc.id, tcc.situacao) FROM TipoCarroceria tcc "+
    "WHERE tcc.situacao IS NOT NULL "+
    "AND tcc.situacao = :situacao")
    List<TipoCarroceriaDTO> listarTiposCarroceriaPorSituacao(@Param("situacao") SituacaoEnum situacao);

    @Query("SELECT tcc FROM TipoCarroceria tcc "+
    "WHERE tcc.situacao IS NOT NULL "+
    "AND tcc.id = :id "+
    "AND tcc.situacao = :situacao")
    TipoCarroceria buscarTpCarroceriaPorIdPorSituacao(@Param("id") TipoCarroceriaEnum id,
                                                      @Param("situacao") SituacaoEnum situacao);
}
