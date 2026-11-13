package com.acme.carroApi.dao;

import com.acme.carroApi.dto.CarroDTO;
import com.acme.carroApi.entidade.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarroDAO extends JpaRepository<Carro, Long> {
    @Query("SELECT new com.acme.carroApi.dto.CarroDTO(c.id, c.modelo, c.fabricante.id, "+
    "c.ano, c.cor.id, c.qtdPortas, c.km, c.cidadeUf.id, c.tpCambio.id, c.tpCarroceria.id, "+
    "c.tpCombustivel.id, c.pgtoLicenca, c.pgtoIpva, c.venda, c.valorAnuncio) FROM Carro c ")
    List<CarroDTO> listarCarros();
}
