package com.acme.carroApi.dto.carro;

import com.acme.carroApi.constante.AfirmacaoEnum;
import com.acme.carroApi.constante.CidadeUfEnum;
import com.acme.carroApi.constante.CorEnum;
import com.acme.carroApi.constante.FabricanteEnum;
import com.acme.carroApi.constante.TipoCambioEnum;
import com.acme.carroApi.constante.TipoCarroceriaEnum;
import com.acme.carroApi.constante.TipoCombustivelEnum;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.validator.constraints.Length;

@Data
@NoArgsConstructor
public class CadastroCarroDTO {
    @NotEmpty(message = "Modelo não pode ser nulo.")
    @Length(min = 1, max = 20)
    private String modelo;

    @NotNull(message = "Anunciante não pode ser nulo.")
    private Long idAnunciante;

    @NotNull(message = "Fabricante não pode ser nulo.")
    private FabricanteEnum fabricante;

    @NotNull(message = "Ano não pode ser nulo.")
    private Integer ano;

    @NotNull(message = "Cor não pode ser nulo.")
    private CorEnum cor;

    @NotNull(message = "Qtd portas não pode ser nulo.")
    private Integer qtdPortas;

    @NotNull(message = "Km não pode ser nulo.")
    private Integer km;

    @NotEmpty(message = "Placa não pode ser nulo.")
    private String placa;

    @NotNull(message = "Cidade/UF não pode ser nulo.")
    private CidadeUfEnum cidadeUf;

    @NotNull(message = "Tipo de câmbio não pode ser nulo.")
    private TipoCambioEnum tpCambio;

    @NotNull(message = "Tipo de carroceria não pode ser nulo.")
    private TipoCarroceriaEnum tpCarroceria;

    @NotNull(message = "Tipo de combustível não pode ser nulo.")
    private TipoCombustivelEnum tpCombustivel;

    @NotNull(message = "Pagamento de licença não pode ser nulo.")
    private AfirmacaoEnum pgtoLicenca;

    @NotNull(message = "Pagamento de IPVA não pode ser nulo.")
    private AfirmacaoEnum pgtoIpva;

    @NotNull(message = "Valor do anúncio não pode ser nulo.")
    private Double valorAnuncio;
}
