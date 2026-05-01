package br.com.challenge.ceptracker.usecase;

import br.com.challenge.ceptracker.domain.Cep;
import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import br.com.challenge.ceptracker.gateway.ConsultaCepLogGateway;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class ListarConsultasUseCase {

    private final ConsultaCepLogGateway consultaCepLogGateway;

    public ListarConsultasUseCase(ConsultaCepLogGateway consultaCepLogGateway) {
        this.consultaCepLogGateway = consultaCepLogGateway;
    }

    public Page<ConsultaCepLog> findAll(Pageable pageable) {
        return consultaCepLogGateway.findAll(pageable);
    }

    public Page<ConsultaCepLog> findByCep(String cepValue, Pageable pageable) {
        Cep cep = new Cep(cepValue);
        return consultaCepLogGateway.findByCep(cep.value(), pageable);
    }
}
