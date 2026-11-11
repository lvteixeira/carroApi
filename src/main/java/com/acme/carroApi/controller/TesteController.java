package com.acme.carroApi.controller;

import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.constante.SituacaoVendaEnum;
import com.acme.carroApi.dao.TipoCombustivelDAO;
import com.acme.carroApi.dao.VendaDAO;
import com.acme.carroApi.dto.TipoCombustivelDTO;
import com.acme.carroApi.dto.VendaDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class TesteController {
    private final Logger LOG = LoggerFactory.getLogger(TesteController.class);

    @Autowired
    private TipoCombustivelDAO tpCombustivelDAO;

    @GetMapping("/v1/teste")
    public ResponseEntity<List<TipoCombustivelDTO>> teste() {
        LOG.info("~>> TESTE CONTROLLER");
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(tpCombustivelDAO.listarTiposCombustivelPorSituacao(SituacaoEnum.A));
    }
}
