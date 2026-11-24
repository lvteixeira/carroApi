package com.acme.carroApi.dao;

import com.acme.carroApi.constante.CidadeUfEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.dto.CidadeUfDTO;
import com.acme.carroApi.entidade.CidadeUf;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CidadeUfDAO extends JpaRepository<CidadeUf, CidadeUfEnum> {
    @Query("SELECT new com.acme.carroApi.dto.CidadeUfDTO(cuf.id, cuf.situacao) FROM CidadeUf cuf "+
    "WHERE cuf.situacao IS NOT NULL "+
    "AND cuf.situacao = :situacao")
    List<CidadeUfDTO> listarCidadesUfPorSituacao(@Param("situacao") SituacaoEnum situacao);

    @Query("SELECT cuf FROM CidadeUf cuf "+
    "WHERE cuf.situacao IS NOT NULL "+
    "AND cuf.id = :id "+
    "AND cuf.situacao = :situacao")
    CidadeUf buscarCidadeUfPorIdPorSituacao(@Param("id") CidadeUfEnum id,
                                            @Param("situacao") SituacaoEnum situacao);
}
