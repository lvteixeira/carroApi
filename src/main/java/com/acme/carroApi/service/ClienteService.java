package com.acme.carroApi.service;

import com.acme.carroApi.dao.ClienteDAO;
import com.acme.carroApi.dto.ClienteDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ClienteService {
    private static final Logger LOG = LoggerFactory.getLogger(ClienteService.class);

    private final ClienteDAO clienteDAO;

    @Autowired
    public ClienteService(ClienteDAO clienteDAO) {
        this.clienteDAO = clienteDAO;
    }

    public Page<ClienteDTO> listarClientes(Pageable paginacao) {
        return clienteDAO.listarClientes(paginacao);
    }
}
