package com.acme.carroApi.service;

import com.acme.carroApi.dao.CarroDAO;
import com.acme.carroApi.dto.carro.CarroDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CarroService {
    private final CarroDAO carroDAO;

    @Autowired
    public CarroService(CarroDAO carroDAO) {
        this.carroDAO = carroDAO;
    }

    public List<CarroDTO> listarCarros() throws Exception {
        return carroDAO.listarCarros();
    }
}
