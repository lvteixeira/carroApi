package com.acme.carroApi.controller;

import com.acme.carroApi.dto.ClienteDTO;
import com.acme.carroApi.service.ClienteService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/v1/cliente")
public class ClienteController {
    private static final Logger LOG = LoggerFactory.getLogger(ClienteController.class);

    @Autowired
    ClienteService servicoCliente;

    @GetMapping
    public ResponseEntity<Page<ClienteDTO>> listarClientes(
            @PageableDefault(
                    page = 0, size = 20, sort = "id", direction = Sort.Direction.DESC
            )Pageable paginacao) throws Exception {
        LOG.info("LISTAR CLIENTES");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(servicoCliente.listarClientes(paginacao));
    }
}
