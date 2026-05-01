package br.com.challenge.ceptracker.controller;

import br.com.challenge.ceptracker.controller.dto.CepResponse;
import br.com.challenge.ceptracker.mapper.CepMapper;
import br.com.challenge.ceptracker.usecase.ConsultarCepUseCase;
import io.swagger.v3.oas.annotations.Operation;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/ceps")
public class CepController {

    private final ConsultarCepUseCase consultarCepUseCase;

    public CepController(ConsultarCepUseCase consultarCepUseCase) {
        this.consultarCepUseCase = consultarCepUseCase;
    }

    @Operation(summary = "Consulta endereço por CEP")
    @GetMapping("/{cep}")
    public ResponseEntity<CepResponse> consultar(@PathVariable String cep) {
        return ResponseEntity.ok(CepMapper.toResponse(consultarCepUseCase.execute(cep)));
    }
}
