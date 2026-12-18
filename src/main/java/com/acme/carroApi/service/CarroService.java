package com.acme.carroApi.service;

import com.acme.carroApi.constante.AfirmacaoEnum;
import com.acme.carroApi.constante.ErroEnum;
import com.acme.carroApi.constante.SituacaoEnum;
import com.acme.carroApi.dao.CarroDAO;
import com.acme.carroApi.dao.CidadeUfDAO;
import com.acme.carroApi.dao.ClienteDAO;
import com.acme.carroApi.dao.CorDAO;
import com.acme.carroApi.dao.FabricanteDAO;
import com.acme.carroApi.dao.TipoCambioDAO;
import com.acme.carroApi.dao.TipoCarroceriaDAO;
import com.acme.carroApi.dao.TipoCombustivelDAO;
import com.acme.carroApi.dto.carro.AtualizarCarroDTO;
import com.acme.carroApi.dto.carro.CadastroCarroDTO;
import com.acme.carroApi.dto.carro.CarroDTO;
import com.acme.carroApi.entidade.Carro;
import com.acme.carroApi.entidade.CidadeUf;
import com.acme.carroApi.entidade.Cliente;
import com.acme.carroApi.entidade.Cor;
import com.acme.carroApi.entidade.Fabricante;
import com.acme.carroApi.entidade.TipoCambio;
import com.acme.carroApi.entidade.TipoCarroceria;
import com.acme.carroApi.entidade.TipoCombustivel;
import com.acme.carroApi.exception.CarroApiException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class CarroService {
    private final CarroDAO carroDAO;
    private final ClienteDAO clienteDAO;
    private final FabricanteDAO fabricanteDAO;
    private final CorDAO corDAO;
    private final CidadeUfDAO cidadeUfDAO;
    private final TipoCambioDAO tpCambioDAO;
    private final TipoCarroceriaDAO tpCarroceriaDAO;
    private final TipoCombustivelDAO tpCombustivelDAO;

    @Autowired
    public CarroService(CarroDAO carroDAO, ClienteDAO clienteDAO, FabricanteDAO fabricanteDAO,
                        CorDAO corDAO, CidadeUfDAO cidadeUfDAO, TipoCambioDAO tpCambioDAO,
                        TipoCarroceriaDAO tpCarroceriaDAO, TipoCombustivelDAO tpCombustivelDAO) {
        this.carroDAO = carroDAO;
        this.clienteDAO = clienteDAO;
        this.fabricanteDAO = fabricanteDAO;
        this.corDAO = corDAO;
        this.cidadeUfDAO = cidadeUfDAO;
        this.tpCambioDAO = tpCambioDAO;
        this.tpCarroceriaDAO = tpCarroceriaDAO;
        this.tpCombustivelDAO = tpCombustivelDAO;
    }

    public Page<CarroDTO> listarCarros(Pageable paginacao) throws Exception {
        return carroDAO.listarCarros(paginacao);
    }

    public CarroDTO obterCarroPorId(Long idCarro) throws Exception {
        CarroDTO carro = carroDAO.buscarCarroPorId(idCarro);

        if(carro == null) {
            throw new CarroApiException(
                    ErroEnum.REG_INVLD.name()
            );
        }

        return carro;
    }

    public void cadastrarCarro(CadastroCarroDTO solctCadastroCarro) throws Exception {
        String placaCadastrada = carroDAO
                .buscarPlacaPorNumero(solctCadastroCarro.getPlaca());

        if(placaCadastrada != null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CARRO_JA_CADASTRADO.name()
            );
        }

        Cliente clienteAnunciante = clienteDAO
                .buscarClienteAnunciantePorId(solctCadastroCarro.getIdAnunciante());

        if(clienteAnunciante == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CLIENTE_INVALIDO.name()
            );
        }

        Carro carro = new Carro();

        carro.setAnunciante(clienteAnunciante);

        Fabricante fabricante = fabricanteDAO
                .buscarFabricantePorIdPorSituacao(solctCadastroCarro.getFabricante(),
                        SituacaoEnum.A);

        if(fabricante == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_FABRICANTE_INVALIDO.name()
            );
        }

        carro.setFabricante(fabricante);

        Cor cor = corDAO
                .buscarCorPorIdPorSituacao(solctCadastroCarro.getCor(),
                        SituacaoEnum.A);

        if(cor == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_COR_INVALIDO.name()
            );
        }

        carro.setCor(cor);

        CidadeUf cidadeUf = cidadeUfDAO
                .buscarCidadeUfPorIdPorSituacao(solctCadastroCarro.getCidadeUf(),
                        SituacaoEnum.A);

        if(cidadeUf == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CDD_UF_INVALIDO.name()
            );
        }

        carro.setCidadeUf(cidadeUf);

        TipoCambio tpCambio = tpCambioDAO
                .buscarTpCambioPorIdPorSituacao(solctCadastroCarro.getTpCambio(),
                        SituacaoEnum.A);

        if(tpCambio == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_TP_CAMBIO_INVALIDO.name()
            );
        }

        carro.setTpCambio(tpCambio);

        TipoCarroceria tpCarroceria = tpCarroceriaDAO
                .buscarTpCarroceriaPorIdPorSituacao(solctCadastroCarro.getTpCarroceria(),
                        SituacaoEnum.A);

        if(tpCarroceria == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_TP_CARROCERIA_INVALIDO.name()
            );
        }

        carro.setTpCarroceria(tpCarroceria);

        TipoCombustivel tpCombustivel = tpCombustivelDAO
                .buscarTpCombustivelPorIdPorSituacao(solctCadastroCarro.getTpCombustivel(),
                        SituacaoEnum.A);

        if(tpCombustivel == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_TP_CMBSTV_INVALIDO.name()
            );
        }

        carro.setTpCombustivel(tpCombustivel);

        carro.setModelo(solctCadastroCarro.getModelo());
        carro.setAno(solctCadastroCarro.getAno());
        carro.setQtdPortas(solctCadastroCarro.getQtdPortas());
        carro.setKm(solctCadastroCarro.getKm());
        carro.setPlaca(solctCadastroCarro.getPlaca());
        carro.setPgtoLicenca(AfirmacaoEnum.S);
        carro.setPgtoIpva(AfirmacaoEnum.S);
        carro.setVenda(AfirmacaoEnum.N);
        carro.setValorAnuncio(solctCadastroCarro.getValorAnuncio());

        carroDAO.save(carro);
    }

    public void removerCarro(Long idCarro) throws Exception {
        CarroDTO carro = carroDAO.buscarCarroPorId(idCarro);

        if(carro == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CARRO_INVALIDO.name()
            );
        }

        carroDAO.deleteById(carro.getId());
    }

    public void atualizarCarro(Long id, AtualizarCarroDTO solctAtualizarCarro) throws Exception {
        Carro carro = carroDAO
                .buscarCarroPorIdAlterarCarro(id);

        if(carro == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CARRO_INVALIDO.name()
            );
        }

        Cliente clienteAnunciante = clienteDAO
                .buscarClienteAnunciantePorId(solctAtualizarCarro.getIdAnunciante());

        if(clienteAnunciante == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CLIENTE_INVALIDO.name()
            );
        }

        carro.setAnunciante(clienteAnunciante);

        Fabricante fabricante = fabricanteDAO
                .buscarFabricantePorIdPorSituacao(solctAtualizarCarro.getFabricante(),
                        SituacaoEnum.A);

        if(fabricante == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_FABRICANTE_INVALIDO.name()
            );
        }

        carro.setFabricante(fabricante);

        Cor cor = corDAO
                .buscarCorPorIdPorSituacao(solctAtualizarCarro.getCor(),
                        SituacaoEnum.A);

        if(cor == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_COR_INVALIDO.name()
            );
        }

        carro.setCor(cor);

        CidadeUf cidadeUf = cidadeUfDAO
                .buscarCidadeUfPorIdPorSituacao(solctAtualizarCarro.getCidadeUf(),
                        SituacaoEnum.A);

        if(cidadeUf == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_CDD_UF_INVALIDO.name()
            );
        }

        carro.setCidadeUf(cidadeUf);

        TipoCambio tpCambio = tpCambioDAO
                .buscarTpCambioPorIdPorSituacao(solctAtualizarCarro.getTpCambio(),
                        SituacaoEnum.A);

        if(tpCambio == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_TP_CAMBIO_INVALIDO.name()
            );
        }

        carro.setTpCambio(tpCambio);

        TipoCarroceria tpCarroceria = tpCarroceriaDAO
                .buscarTpCarroceriaPorIdPorSituacao(solctAtualizarCarro.getTpCarroceria(),
                        SituacaoEnum.A);

        if(tpCarroceria == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_TP_CARROCERIA_INVALIDO.name()
            );
        }

        carro.setTpCarroceria(tpCarroceria);

        TipoCombustivel tpCombustivel = tpCombustivelDAO
                .buscarTpCombustivelPorIdPorSituacao(solctAtualizarCarro.getTpCombustivel(),
                        SituacaoEnum.A);

        if(tpCombustivel == null) {
            throw new CarroApiException(
                    ErroEnum.ERR_TP_CMBSTV_INVALIDO.name()
            );
        }

        carro.setTpCombustivel(tpCombustivel);

        carro.setModelo(solctAtualizarCarro.getModelo());
        carro.setAno(solctAtualizarCarro.getAno());
        carro.setQtdPortas(solctAtualizarCarro.getQtdPortas());
        carro.setKm(solctAtualizarCarro.getKm());
        carro.setPlaca(solctAtualizarCarro.getPlaca());
        carro.setPgtoLicenca(solctAtualizarCarro.getPgtoLicenca());
        carro.setPgtoIpva(solctAtualizarCarro.getPgtoIpva());
        carro.setValorAnuncio(solctAtualizarCarro.getValorAnuncio());

        carroDAO.save(carro);
    }
}
