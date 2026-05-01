package br.com.challenge.ceptracker.domain;

import br.com.challenge.ceptracker.exception.InvalidCepException;

public record Cep(String value) {

    private static final String CEP_PATTERN = "\\d{8}";

    public Cep {
        if (value == null || !value.matches(CEP_PATTERN)) {
            throw new InvalidCepException("CEP deve conter exatamente 8 dígitos numéricos.");
        }
    }
}
