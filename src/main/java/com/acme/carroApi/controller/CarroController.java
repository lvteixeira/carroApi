package com.acme.carroApi.controller;

import com.acme.carroApi.dto.carro.AtualizarCarroDTO;
import com.acme.carroApi.dto.carro.CadastroCarroDTO;
import com.acme.carroApi.dto.carro.CarroDTO;
import com.acme.carroApi.service.CarroService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/carro")
public class CarroController {
    private static final Logger LOG = LoggerFactory.getLogger(CarroController.class);

    @Autowired
    CarroService servicoCarro;

    @GetMapping
    ResponseEntity<Page<CarroDTO>> listarCarros(
            @PageableDefault(
                    page = 0, size = 20, sort = "id", direction = Sort.Direction.DESC
            )Pageable paginacao) throws Exception {
        LOG.info("LISTAR CARROS");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(servicoCarro.listarCarros(paginacao));
    }

    @GetMapping("{id}")
    ResponseEntity<CarroDTO> obterCarroPorId(@PathVariable("id") Long id) throws Exception {
        LOG.info("BUSCAR CARRO ID "+id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(servicoCarro.obterCarroPorId(id));
    }

    @PostMapping
    ResponseEntity<Void> cadastrarCarro(@RequestBody @Valid
                                        CadastroCarroDTO solctCadastroCarro) throws Exception {
        LOG.info("CADASTRAR CARRO");
        servicoCarro.cadastrarCarro(solctCadastroCarro);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .build();
    }

    @DeleteMapping("{id}")
    ResponseEntity<Void> removerCarro(@PathVariable("id") Long id) throws Exception {
        LOG.info("REMOVER CARRO ID "+id);
        servicoCarro.removerCarro(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }

    @PutMapping("{id}")
    ResponseEntity<Void> atualizarCarro(@PathVariable("id") Long id, @RequestBody @Valid
                                        AtualizarCarroDTO solctAtualizarCarro) throws Exception {
        LOG.info("ATUALIZAR CARRO ID "+id);
        servicoCarro.atualizarCarro(id, solctAtualizarCarro);
        return ResponseEntity
                .status(HttpStatus.OK)
                .build();
    }
}
