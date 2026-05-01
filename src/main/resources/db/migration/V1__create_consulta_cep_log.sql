CREATE TABLE consulta_cep_log (
    id UUID PRIMARY KEY,
    cep VARCHAR(8) NOT NULL,
    logradouro VARCHAR(255),
    bairro VARCHAR(255),
    localidade VARCHAR(255),
    uf VARCHAR(2),
    status VARCHAR(30) NOT NULL,
    mensagem_erro VARCHAR(500),
    data_hora_consulta TIMESTAMP NOT NULL
);

CREATE INDEX idx_consulta_cep_log_cep ON consulta_cep_log (cep);
CREATE INDEX idx_consulta_cep_log_data_hora ON consulta_cep_log (data_hora_consulta);
