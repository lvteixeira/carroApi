package com.acme.carroApi.dao;

import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.dto.CorDTO;
import com.acme.carroApi.entidade.Cor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CorDAO extends JpaRepository<Cor, CorEnum> {
    @Query("SELECT new com.acme.carroApi.dto.CorDTO(c.id, c.situacao) FROM Cor c "+
    "WHERE c.situacao IS NOT NULL "+
    "AND c.situacao = :situacao")
    List<CorDTO> listarCoresPorSituacao(SituacaoEnum situacao);

    @Query("SELECT c FROM Cor c "+
    "WHERE c.situacao IS NOT NULL "+
    "AND c.id = :id "+
    "AND c.situacao = :situacao")
    Cor buscarCorPorIdPorSituacao(@Param("id") CorEnum id,
                                  @Param("situacao") SituacaoEnum situacao);
}
