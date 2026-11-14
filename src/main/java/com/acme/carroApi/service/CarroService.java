package com.acme.carroApi.service;

import com.acme.carroApi.constante.ErroEnum;
import com.acme.carroApi.dao.CarroDAO;
import com.acme.carroApi.dto.carro.CarroDTO;
import com.acme.carroApi.exception.RegistroInvalidoException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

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

    public CarroDTO obterCarroPorId(Long idCarro) throws Exception {
        CarroDTO carro = carroDAO.buscarCarroPorId(idCarro);

        if(Objects.isNull(carro)) {
            throw new RegistroInvalidoException(
                    ErroEnum.REG_CAR_INVLD.name()
            );
        }

        return carro;
    }
}
