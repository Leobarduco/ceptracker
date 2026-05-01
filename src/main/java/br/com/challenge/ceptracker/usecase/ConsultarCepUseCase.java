package br.com.challenge.ceptracker.usecase;

import br.com.challenge.ceptracker.domain.Address;
import br.com.challenge.ceptracker.domain.Cep;
import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import br.com.challenge.ceptracker.domain.ConsultaStatus;
import br.com.challenge.ceptracker.exception.CepNotFoundException;
import br.com.challenge.ceptracker.exception.ExternalApiException;
import br.com.challenge.ceptracker.gateway.CepGateway;
import br.com.challenge.ceptracker.gateway.ConsultaCepLogGateway;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.LocalDateTime;

@Service
public class ConsultarCepUseCase {

    private final CepGateway cepGateway;
    private final ConsultaCepLogGateway consultaCepLogGateway;
    private final Clock clock;

    public ConsultarCepUseCase(CepGateway cepGateway, ConsultaCepLogGateway consultaCepLogGateway, Clock clock) {
        this.cepGateway = cepGateway;
        this.consultaCepLogGateway = consultaCepLogGateway;
        this.clock = clock;
    }

    public Address execute(String cepValue) {
        Cep cep = new Cep(cepValue);
        LocalDateTime dataHoraConsulta = LocalDateTime.now(clock);

        try {
            Address address = cepGateway.findByCep(cep.value());
            consultaCepLogGateway.save(ConsultaCepLog.success(address, dataHoraConsulta));
            return address;
        } catch (CepNotFoundException exception) {
            consultaCepLogGateway.save(ConsultaCepLog.failure(
                    cep.value(),
                    ConsultaStatus.NAO_ENCONTRADO,
                    exception.getMessage(),
                    dataHoraConsulta
            ));
            throw exception;
        } catch (ExternalApiException exception) {
            consultaCepLogGateway.save(ConsultaCepLog.failure(
                    cep.value(),
                    ConsultaStatus.ERRO,
                    exception.getMessage(),
                    dataHoraConsulta
            ));
            throw exception;
        }
    }
}
