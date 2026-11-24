package com.acme.carroApi.dao;

import com.acme.carroApi.constante.SituacaoVendaEnum;
import com.acme.carroApi.dto.VendaDTO;
import com.acme.carroApi.entidade.Venda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VendaDAO extends JpaRepository<Venda, Long> {
    @Query("SELECT new com.acme.carroApi.dto.VendaDTO(v.id, v.vendedor.id, v.comprador.id, "+
    "v.carro.id, v.situacao) FROM Venda v "+
    "WHERE v.situacao IS NOT NULL "+
    "AND v.situacao = :situacao")
    List<VendaDTO> listarVendasPorSituacao(@Param("situacao") SituacaoVendaEnum situacao);
}
