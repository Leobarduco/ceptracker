package br.com.challenge.ceptracker.domain;

public record Address(
        String cep,
        String logradouro,
        String bairro,
        String localidade,
        String uf
) {
}
