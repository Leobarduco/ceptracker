package br.com.challenge.ceptracker.domain;

import br.com.challenge.ceptracker.exception.InvalidCepException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CepTest {

    @Test
    void shouldCreateCepWhenValueHasEightDigits() {
        assertDoesNotThrow(() -> new Cep("01001000"));
    }

    @Test
    void shouldRejectCepWithLetters() {
        assertThrows(InvalidCepException.class, () -> new Cep("01001A00"));
    }

    @Test
    void shouldRejectCepWithInvalidLength() {
        assertThrows(InvalidCepException.class, () -> new Cep("0100100"));
    }
}
