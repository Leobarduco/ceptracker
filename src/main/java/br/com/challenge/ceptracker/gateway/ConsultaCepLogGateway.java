package br.com.challenge.ceptracker.gateway;

import br.com.challenge.ceptracker.domain.ConsultaCepLog;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface ConsultaCepLogGateway {

    ConsultaCepLog save(ConsultaCepLog consultaCepLog);

    Page<ConsultaCepLog> findAll(Pageable pageable);

    Page<ConsultaCepLog> findByCep(String cep, Pageable pageable);
}
