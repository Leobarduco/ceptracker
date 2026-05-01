package br.com.challenge.ceptracker.gateway.dto;

public record ExternalCepResponse(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf
) {
}
