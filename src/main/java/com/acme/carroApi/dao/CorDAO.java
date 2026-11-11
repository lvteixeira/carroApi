package com.acme.carroApi.dao;

import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.entidade.Cor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CorDAO extends JpaRepository<Cor, CorEnum> {
}
