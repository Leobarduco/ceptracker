package br.com.challenge.ceptracker.domain;

import java.time.LocalDateTime;
import java.util.UUID;

public record ConsultaCepLog(
        UUID id,
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf,
        ConsultaStatus status,
        String mensagemErro,
        LocalDateTime dataHoraConsulta
) {
    public static ConsultaCepLog success(Address address, LocalDateTime dataHoraConsulta) {
        return new ConsultaCepLog(
                UUID.randomUUID(),
                address.cep(),
                address.logradouro(),
                address.bairro(),
                address.localidade(),
                address.uf(),
                ConsultaStatus.SUCESSO,
                null,
                dataHoraConsulta
        );
    }

    public static ConsultaCepLog failure(String cep, ConsultaStatus status, String mensagemErro, LocalDateTime dataHoraConsulta) {
        return new ConsultaCepLog(
                UUID.randomUUID(),
                cep,
                null,
                null,
                null,
                null,
                status,
                mensagemErro,
                dataHoraConsulta
        );
    }
}
