package br.com.challenge.ceptracker.mapper;

import br.com.challenge.ceptracker.controller.dto.ConsultaCepLogResponse;
import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import br.com.challenge.ceptracker.domain.ConsultaStatus;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ConsultaCepLogMapperTest {

    @Test
    void shouldFormatDataHoraConsultaInBrazilianReadablePattern() {
        ConsultaCepLog domain = new ConsultaCepLog(
                UUID.fromString("8c6a4215-dc0b-407b-80e5-f9ccc0c06e90"),
                "01001000",
                "Praça da Sé",
                "Sé",
                "São Paulo",
                "SP",
                ConsultaStatus.SUCESSO,
                null,
                LocalDateTime.of(2026, 4, 30, 22, 34, 52, 313007000)
        );

        ConsultaCepLogResponse response = ConsultaCepLogMapper.toResponse(domain);

        assertEquals("30-04-2026 Hora 22:34:52", response.dataHoraConsulta());
    }
}
