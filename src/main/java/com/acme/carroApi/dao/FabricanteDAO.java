package com.acme.carroApi.dao;

import com.acme.carroApi.constante.FabricanteEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.dto.FabricanteDTO;
import com.acme.carroApi.entidade.Fabricante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FabricanteDAO extends JpaRepository<Fabricante, FabricanteEnum> {
    @Query("SELECT new com.acme.carroApi.dto.FabricanteDTO(f.id, f.situacao) FROM Fabricante f "+
    "WHERE f.situacao IS NOT NULL "+
    "AND f.situacao = :situacao")
    List<FabricanteDTO> listarFabricantesPorSituacao(@Param("situacao") SituacaoEnum situacao);

    @Query("SELECT f FROM Fabricante f "+
    "WHERE f.situacao IS NOT NULL "+
    "AND f.id = :id "+
    "AND f.situacao = :situacao")
    Fabricante buscarFabricantePorIdPorSituacao(@Param("id") FabricanteEnum id,
                                                @Param("situacao") SituacaoEnum situacao);
}
