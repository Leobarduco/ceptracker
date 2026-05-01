package br.com.challenge.ceptracker.mapper;

import br.com.challenge.ceptracker.controller.dto.ConsultaCepLogResponse;
import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import br.com.challenge.ceptracker.entity.ConsultaCepLogEntity;

import java.time.format.DateTimeFormatter;

public final class ConsultaCepLogMapper {

    private static final DateTimeFormatter DATA_HORA_RESPONSE_FORMATTER =
            DateTimeFormatter.ofPattern("dd-MM-yyyy 'Hora' HH:mm:ss");

    private ConsultaCepLogMapper() {
    }

    public static ConsultaCepLogEntity toEntity(ConsultaCepLog domain) {
        ConsultaCepLogEntity entity = new ConsultaCepLogEntity();
        entity.setId(domain.id());
        entity.setCep(domain.cep());
        entity.setLogradouro(domain.logradouro());
        entity.setBairro(domain.bairro());
        entity.setLocalidade(domain.localidade());
        entity.setUf(domain.uf());
        entity.setStatus(domain.status());
        entity.setMensagemErro(domain.mensagemErro());
        entity.setDataHoraConsulta(domain.dataHoraConsulta());
        return entity;
    }

    public static ConsultaCepLog toDomain(ConsultaCepLogEntity entity) {
        return new ConsultaCepLog(
                entity.getId(),
                entity.getCep(),
                entity.getLogradouro(),
                entity.getBairro(),
                entity.getLocalidade(),
                entity.getUf(),
                entity.getStatus(),
                entity.getMensagemErro(),
                entity.getDataHoraConsulta()
        );
    }

    public static ConsultaCepLogResponse toResponse(ConsultaCepLog domain) {
        return new ConsultaCepLogResponse(
                domain.id(),
                domain.cep(),
                domain.logradouro(),
                domain.bairro(),
                domain.localidade(),
                domain.uf(),
                domain.status(),
                domain.mensagemErro(),
                DATA_HORA_RESPONSE_FORMATTER.format(domain.dataHoraConsulta())
        );
    }
}
