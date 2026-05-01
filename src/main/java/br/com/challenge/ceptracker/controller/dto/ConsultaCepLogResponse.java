package br.com.challenge.ceptracker.controller.dto;

import br.com.challenge.ceptracker.domain.ConsultaStatus;

import java.util.UUID;

public record ConsultaCepLogResponse(
        UUID id,
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf,
        ConsultaStatus status,
        String mensagemErro,
        String dataHoraConsulta
) {
}
