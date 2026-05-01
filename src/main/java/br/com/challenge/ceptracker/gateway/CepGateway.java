package br.com.challenge.ceptracker.gateway;

import br.com.challenge.ceptracker.domain.Address;

public interface CepGateway {

    Address findByCep(String cep);
}
