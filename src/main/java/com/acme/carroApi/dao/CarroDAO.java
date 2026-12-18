package com.acme.carroApi.dao;

import com.acme.carroApi.dto.carro.CarroDTO;
import com.acme.carroApi.dto.carro.CarroGridDTO;
import com.acme.carroApi.dto.carro.DetalheCarroDTO;
import com.acme.carroApi.entidade.Carro;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarroDAO extends JpaRepository<Carro, Long> {
    @Query("SELECT new com.acme.carroApi.dto.carro.CarroDTO(c.id, c.modelo, c.fabricante.id, "+
            "c.ano, c.cor.id, c.qtdPortas, c.km, c.cidadeUf.id, c.tpCambio.id, c.tpCarroceria.id, "+
            "c.tpCombustivel.id, c.pgtoLicenca, c.pgtoIpva, c.venda, c.valorAnuncio) FROM Carro c ")
    Page<CarroDTO> listarCarros(Pageable pageable);

    @Query("SELECT new com.acme.carroApi.dto.carro.CarroDTO(c.id, c.modelo, c.fabricante.id, "+
            "c.ano, c.cor.id, c.qtdPortas, c.km, c.cidadeUf.id, c.tpCambio.id, c.tpCarroceria.id, "+
            "c.tpCombustivel.id, c.pgtoLicenca, c.pgtoIpva, c.venda, c.valorAnuncio) FROM Carro c "+
            "WHERE c.id = :id")
    CarroDTO buscarCarroPorId(@Param("id") Long id);

    @Query("SELECT new com.acme.carroApi.dto.carro.CarroGridDTO(c.id, c.modelo, c.fabricante.id, "+
    "c.ano, c.cidadeUf.id, c.valorAnuncio) FROM Carro c")
    List<CarroGridDTO> listarCarrosGrid();

    @Query("SELECT new com.acme.carroApi.dto.carro.DetalheCarroDTO(c.id, c.cor.id, c.qtdPortas, "+
    "c.km, c.tpCambio.id, c.tpCarroceria.id, c.tpCombustivel.id, "+
    "c.pgtoLicenca, c.pgtoIpva) FROM Carro c "+
    "WHERE c.id = :id")
    DetalheCarroDTO visualizarCarro(@Param("id") Long id);

    @Query("SELECT c.placa FROM Carro c WHERE c.placa IS NOT NULL AND c.placa = :numeroPlaca")
    String buscarPlacaPorNumero(@Param("numeroPlaca") String numeroPlaca);

    @Query("SELECT c FROM Carro c "+
    "WHERE c.id = :id")
    Carro buscarCarroPorIdAlterarCarro(@Param("id") Long id);
}
