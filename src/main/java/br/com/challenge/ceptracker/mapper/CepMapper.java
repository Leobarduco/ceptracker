package br.com.challenge.ceptracker.mapper;

import br.com.challenge.ceptracker.controller.dto.CepResponse;
import br.com.challenge.ceptracker.domain.Address;
import br.com.challenge.ceptracker.gateway.dto.ExternalCepResponse;

public final class CepMapper {

    private CepMapper() {
    }

    public static Address toDomain(ExternalCepResponse response) {
        return new Address(
                response.cep(),
                response.logradouro(),
                response.bairro(),
                response.localidade(),
                response.uf()
        );
    }

    public static CepResponse toResponse(Address address) {
        return new CepResponse(
                address.cep(),
                address.logradouro(),
                address.bairro(),
                address.localidade(),
                address.uf()
        );
    }
}
