package br.com.challenge.ceptracker.controller.dto;

public record CepResponse(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf
) {
}
