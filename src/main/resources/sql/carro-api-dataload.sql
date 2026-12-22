DECLARE
    c_ativo CONSTANT VARCHAR2(1) := 'A';

    TYPE t_codigos_array IS VARRAY(15) OF VARCHAR2(3);
    TYPE t_nomes_array IS VARRAY(40) OF VARCHAR2(50);

    c_cores CONSTANT t_codigos_array := t_codigos_array(
        'AZL', 'PRE', 'BRA', 'PRA', 'CIN', 'VER', 'VRD', 'AMA', 'MAR', 'LAR'
    );
    c_fabricantes CONSTANT t_codigos_array := t_codigos_array(
        'FIA', 'VKS', 'TOY', 'CVR', 'FOR', 'HON', 'HYU', 'REN', 'NIS', 'JEP',
        'PEU', 'CIT', 'BMW', 'MBZ', 'AUD'
    );
    c_carrocerias CONSTANT t_codigos_array := t_codigos_array(
        'HTC', 'SDN', 'SUV', 'CPE', 'CON', 'WGN', 'PIC', 'VAN', 'MIN', 'CUV'
    );
    c_combustiveis CONSTANT t_codigos_array := t_codigos_array(
        'GAS', 'FLX', 'DIE', 'ETN', 'ELE', 'HIB', 'GNV'
    );
    c_cambios CONSTANT t_codigos_array := t_codigos_array('A', 'M');

    c_nomes CONSTANT t_nomes_array := t_nomes_array(
        'Ana Beatriz Souza', 'Bruno Henrique Lima', 'Camila Oliveira Santos',
        'Daniel Augusto Costa', 'Eduarda Martins Alves', 'Felipe Rodrigues Silva',
        'Gabriela Fernandes Rocha', 'Henrique Barbosa Pereira',
        'Isabela Carvalho Mendes', 'Joao Victor Gomes', 'Karina Ribeiro Dias',
        'Lucas Eduardo Nunes', 'Mariana Almeida Castro', 'Nicolas Teixeira Moraes',
        'Olivia Araujo Freitas', 'Paulo Cesar Monteiro', 'Quenia Cristina Lopes',
        'Rafael Moreira Campos', 'Sabrina Cardoso Vieira', 'Thiago Correia Batista',
        'Ursula Maria Ramos', 'Vitor Hugo Duarte', 'Wesley Martins Braga',
        'Yasmin Ferreira Reis', 'Anderson Pires Melo', 'Beatriz Siqueira Paiva',
        'Caio Vinicius Farias', 'Debora Cristina Neves', 'Erick Goncalves Pinto',
        'Fernanda Tavares Cruz', 'Gustavo Macedo Borges', 'Helena Moura Cunha',
        'Igor Santana Coelho', 'Juliana Prado Lopes', 'Leonardo Sales Miranda',
        'Manuela Rezende Dias', 'Natanael Barros Souza', 'Patricia Queiroz Lima',
        'Ricardo Viana Torres', 'Sonia Regina Andrade'
    );

    c_modelos CONSTANT t_nomes_array := t_nomes_array(
        'Argo Drive 1.3', 'Polo Comfortline', 'Corolla XEi', 'Onix Premier',
        'Ranger Limited', 'Civic Touring', 'Creta Ultimate', 'Duster Iconic',
        'Kicks Exclusive', 'Compass Longitude', '208 Griffe', 'C4 Cactus Feel',
        '320i Sport', 'GLA 200 Advance', 'Q3 Prestige', 'Mobi Like',
        'T-Cross Highline', 'Yaris XLS', 'Tracker Premier', 'Ka Freestyle',
        'HR-V Touring', 'HB20 Platinum', 'Kwid Outsider', 'Frontier Pro4X',
        'Renegade Limited', 'Cronos Precision', 'Virtus Exclusive', 'Corolla Cross XRE',
        'Montana Premier', 'Territory Titanium', 'City Hatch Touring', 'Creta Platinum',
        'Sandero Stepway', 'Sentra Exclusive', '3008 Griffe', 'C3 You',
        'X1 sDrive20i', 'A200 AMG Line', 'Q5 S line', 'Taos Comfortline'
    );

    v_documento VARCHAR2(14);
    v_placa VARCHAR2(7);
    v_anunciante NUMBER;
    v_cor VARCHAR2(3);
    v_fabricante VARCHAR2(3);
    v_tp_cambio VARCHAR2(1);
    v_tp_carroceria VARCHAR2(3);
    v_tp_combustivel VARCHAR2(3);
BEGIN
    MERGE INTO CARRO.CIDADE_UF destino
    USING (SELECT 'SP' AS id, c_ativo AS indic_ativo FROM dual) origem
    ON (destino.ID = origem.id)
    WHEN MATCHED THEN
        UPDATE SET destino.INDIC_ATIVO = origem.indic_ativo
    WHEN NOT MATCHED THEN
        INSERT (ID, INDIC_ATIVO) VALUES (origem.id, origem.indic_ativo);

    FOR indice IN 1 .. c_cores.COUNT LOOP
        MERGE INTO CARRO.COR destino
        USING (SELECT c_cores(indice) AS id, c_ativo AS indic_ativo FROM dual) origem
        ON (destino.ID = origem.id)
        WHEN MATCHED THEN UPDATE SET destino.INDIC_ATIVO = origem.indic_ativo
        WHEN NOT MATCHED THEN INSERT (ID, INDIC_ATIVO)
            VALUES (origem.id, origem.indic_ativo);
    END LOOP;

    FOR indice IN 1 .. c_fabricantes.COUNT LOOP
        MERGE INTO CARRO.FABRICANTE destino
        USING (SELECT c_fabricantes(indice) AS id, c_ativo AS indic_ativo FROM dual) origem
        ON (destino.ID = origem.id)
        WHEN MATCHED THEN UPDATE SET destino.INDIC_ATIVO = origem.indic_ativo
        WHEN NOT MATCHED THEN INSERT (ID, INDIC_ATIVO)
            VALUES (origem.id, origem.indic_ativo);
    END LOOP;

    FOR indice IN 1 .. c_carrocerias.COUNT LOOP
        MERGE INTO CARRO.TP_CARCERIA destino
        USING (SELECT c_carrocerias(indice) AS id, c_ativo AS indic_ativo FROM dual) origem
        ON (destino.ID = origem.id)
        WHEN MATCHED THEN UPDATE SET destino.INDIC_ATIVO = origem.indic_ativo
        WHEN NOT MATCHED THEN INSERT (ID, INDIC_ATIVO)
            VALUES (origem.id, origem.indic_ativo);
    END LOOP;

    FOR indice IN 1 .. c_combustiveis.COUNT LOOP
        MERGE INTO CARRO.TP_CMBSTV destino
        USING (SELECT c_combustiveis(indice) AS id, c_ativo AS indic_ativo FROM dual) origem
        ON (destino.ID = origem.id)
        WHEN MATCHED THEN UPDATE SET destino.INDIC_ATIVO = origem.indic_ativo
        WHEN NOT MATCHED THEN INSERT (ID, INDIC_ATIVO)
            VALUES (origem.id, origem.indic_ativo);
    END LOOP;

    FOR indice IN 1 .. c_cambios.COUNT LOOP
        MERGE INTO CARRO.TP_CMB destino
        USING (SELECT c_cambios(indice) AS id, c_ativo AS indic_ativo FROM dual) origem
        ON (destino.ID = origem.id)
        WHEN MATCHED THEN UPDATE SET destino.INDIC_ATIVO = origem.indic_ativo
        WHEN NOT MATCHED THEN INSERT (ID, INDIC_ATIVO)
            VALUES (origem.id, origem.indic_ativo);
    END LOOP;

    FOR indice IN 1 .. c_nomes.COUNT LOOP
        v_documento := '900000000' || LPAD(TO_CHAR(indice), 2, '0');

        MERGE INTO CARRO.CLIENTE destino
        USING (
            SELECT
                c_nomes(indice) AS nome,
                11981000000 + indice AS telefone,
                'Rua Brasileira, ' || TO_CHAR(100 + indice) || ', Sao Paulo - SP' AS endereco,
                'Cliente teste ' || LPAD(TO_CHAR(indice), 2, '0') AS descricao,
                c_ativo AS indic_ativo,
                v_documento AS documento
            FROM dual
        ) origem
        ON (destino.DOCUMENTO = origem.documento)
        WHEN MATCHED THEN UPDATE SET
            destino.NOME = origem.nome,
            destino.TELEFONE = origem.telefone,
            destino.ENDERECO = origem.endereco,
            destino."DESC" = origem.descricao,
            destino.INDIC_ATIVO = origem.indic_ativo
        WHEN NOT MATCHED THEN INSERT (
            ID, NOME, TELEFONE, ENDERECO, "DESC", INDIC_ATIVO, DOCUMENTO
        ) VALUES (
            CARRO.SEQ_CLIENTE.NEXTVAL,
            origem.nome,
            origem.telefone,
            origem.endereco,
            origem.descricao,
            origem.indic_ativo,
            origem.documento
        );
    END LOOP;

    FOR indice IN 1 .. c_modelos.COUNT LOOP
        v_documento := '900000000' || LPAD(TO_CHAR(indice), 2, '0');
        v_placa := 'BRA2E' || LPAD(TO_CHAR(indice), 2, '0');

        SELECT ID INTO v_anunciante
        FROM CARRO.CLIENTE
        WHERE DOCUMENTO = v_documento;

        v_cor := c_cores(MOD(indice - 1, c_cores.COUNT) + 1);
        v_fabricante := c_fabricantes(MOD(indice - 1, c_fabricantes.COUNT) + 1);
        v_tp_cambio := c_cambios(MOD(indice - 1, c_cambios.COUNT) + 1);
        v_tp_carroceria := c_carrocerias(MOD(indice - 1, c_carrocerias.COUNT) + 1);
        v_tp_combustivel := c_combustiveis(MOD(indice - 1, c_combustiveis.COUNT) + 1);

        MERGE INTO CARRO.CARRO destino
        USING (
            SELECT
                v_placa AS placa,
                c_modelos(indice) AS modelo,
                v_anunciante AS anunciante,
                v_fabricante AS fabricante,
                2020 + MOD(indice - 1, 5) AS ano,
                v_cor AS cor,
                4 AS qtd_portas,
                100 + indice * 10 AS km,
                'SP' AS cidade_uf,
                v_tp_cambio AS tp_cmb,
                v_tp_carroceria AS tp_carceria,
                v_tp_combustivel AS tp_cmbstv,
                'S' AS indic_licenca,
                'S' AS indic_pgto_ipva,
                'N' AS indic_anuncio_venda,
                65000 + indice * 5750 AS valor_anuncio
            FROM dual
        ) origem
        ON (destino.PLACA = origem.placa)
        WHEN MATCHED THEN UPDATE SET
            destino.MODELO = origem.modelo,
            destino.ANUNCIANTE = origem.anunciante,
            destino.FABRICANTE = origem.fabricante,
            destino.ANO = origem.ano,
            destino.COR = origem.cor,
            destino.QTD_PORTAS = origem.qtd_portas,
            destino.KM = origem.km,
            destino.CIDADE_UF = origem.cidade_uf,
            destino.TP_CMB = origem.tp_cmb,
            destino.TP_CARCERIA = origem.tp_carceria,
            destino.TP_CMBSTV = origem.tp_cmbstv,
            destino.INDIC_LICENCA = origem.indic_licenca,
            destino.INDIC_PGTO_IPVA = origem.indic_pgto_ipva,
            destino.INDIC_ANUNCIO_VENDA = origem.indic_anuncio_venda,
            destino.VALOR_ANUNCIO = origem.valor_anuncio
        WHEN NOT MATCHED THEN INSERT (
            ID, ANUNCIANTE, MODELO, FABRICANTE, ANO, COR, QTD_PORTAS,
            KM, PLACA, CIDADE_UF, TP_CMB, TP_CARCERIA, TP_CMBSTV,
            INDIC_LICENCA, INDIC_PGTO_IPVA, INDIC_ANUNCIO_VENDA, VALOR_ANUNCIO
        ) VALUES (
            CARRO.SEQ_CARRO.NEXTVAL,
            origem.anunciante,
            origem.modelo,
            origem.fabricante,
            origem.ano,
            origem.cor,
            origem.qtd_portas,
            origem.km,
            origem.placa,
            origem.cidade_uf,
            origem.tp_cmb,
            origem.tp_carceria,
            origem.tp_cmbstv,
            origem.indic_licenca,
            origem.indic_pgto_ipva,
            origem.indic_anuncio_venda,
            origem.valor_anuncio
        );
    END LOOP;

    COMMIT;
EXCEPTION
    WHEN OTHERS THEN
        ROLLBACK;
        RAISE;
END;
/
