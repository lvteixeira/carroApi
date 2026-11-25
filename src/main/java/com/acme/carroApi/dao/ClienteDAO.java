package com.acme.carroApi.dao;

import com.acme.carroApi.dto.ClienteDTO;
import com.acme.carroApi.entidade.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteDAO extends JpaRepository<Cliente, Long> {
    @Query("SELECT new com.acme.carroApi.dto.ClienteDTO(c.id, c.situacao, c.documento) FROM Cliente c "+
    "WHERE c.id = :id")
    ClienteDTO buscarClientePorId(@Param("id") Long idCliente);

    @Query("SELECT c FROM Cliente c "+
    "WHERE c.id = :id")
    Cliente buscarClienteAnunciantePorId(@Param("id") Long idCliente);
}
