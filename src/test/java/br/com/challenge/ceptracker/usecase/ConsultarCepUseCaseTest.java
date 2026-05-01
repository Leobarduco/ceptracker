package br.com.challenge.ceptracker.usecase;

import br.com.challenge.ceptracker.domain.Address;
import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import br.com.challenge.ceptracker.domain.ConsultaStatus;
import br.com.challenge.ceptracker.exception.CepNotFoundException;
import br.com.challenge.ceptracker.exception.ExternalApiException;
import br.com.challenge.ceptracker.exception.InvalidCepException;
import br.com.challenge.ceptracker.gateway.CepGateway;
import br.com.challenge.ceptracker.gateway.ConsultaCepLogGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Clock;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ConsultarCepUseCaseTest {

    @Mock
    private CepGateway cepGateway;

    @Mock
    private ConsultaCepLogGateway consultaCepLogGateway;

    private ConsultarCepUseCase useCase;

    @BeforeEach
    void setUp() {
        Clock clock = Clock.fixed(Instant.parse("2026-04-29T10:15:30Z"), ZoneId.of("UTC"));
        useCase = new ConsultarCepUseCase(cepGateway, consultaCepLogGateway, clock);
    }

    @Test
    void shouldReturnAddressAndSaveSuccessLog() {
        Address address = new Address("01001000", "Praça da Sé", "Sé", "São Paulo", "SP");
        when(cepGateway.findByCep("01001000")).thenReturn(address);

        Address result = useCase.execute("01001000");

        assertEquals(address, result);

        ArgumentCaptor<ConsultaCepLog> captor = ArgumentCaptor.forClass(ConsultaCepLog.class);
        verify(consultaCepLogGateway).save(captor.capture());
        ConsultaCepLog savedLog = captor.getValue();
        assertEquals("01001000", savedLog.cep());
        assertEquals("Praça da Sé", savedLog.logradouro());
        assertEquals(ConsultaStatus.SUCESSO, savedLog.status());
        assertEquals(LocalDateTime.of(2026, 4, 29, 10, 15, 30), savedLog.dataHoraConsulta());
    }

    @Test
    void shouldSaveNotFoundLogWhenCepDoesNotExist() {
        when(cepGateway.findByCep("99999999")).thenThrow(new CepNotFoundException("CEP não encontrado."));

        assertThrows(CepNotFoundException.class, () -> useCase.execute("99999999"));

        ArgumentCaptor<ConsultaCepLog> captor = ArgumentCaptor.forClass(ConsultaCepLog.class);
        verify(consultaCepLogGateway).save(captor.capture());
        assertEquals(ConsultaStatus.NAO_ENCONTRADO, captor.getValue().status());
        assertEquals("CEP não encontrado.", captor.getValue().mensagemErro());
    }

    @Test
    void shouldSaveErrorLogWhenExternalApiFails() {
        when(cepGateway.findByCep("00000000")).thenThrow(new ExternalApiException("API externa indisponível."));

        assertThrows(ExternalApiException.class, () -> useCase.execute("00000000"));

        ArgumentCaptor<ConsultaCepLog> captor = ArgumentCaptor.forClass(ConsultaCepLog.class);
        verify(consultaCepLogGateway).save(captor.capture());
        assertEquals(ConsultaStatus.ERRO, captor.getValue().status());
        assertEquals("API externa indisponível.", captor.getValue().mensagemErro());
    }

    @Test
    void shouldNotCallGatewayWhenCepIsInvalid() {
        assertThrows(InvalidCepException.class, () -> useCase.execute("abc"));

        verify(cepGateway, never()).findByCep("abc");
        verify(consultaCepLogGateway, never()).save(org.mockito.ArgumentMatchers.any());
    }
}
