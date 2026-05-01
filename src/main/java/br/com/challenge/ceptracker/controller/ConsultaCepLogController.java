package br.com.challenge.ceptracker.controller;

import br.com.challenge.ceptracker.controller.dto.ConsultaCepLogResponse;
import br.com.challenge.ceptracker.mapper.ConsultaCepLogMapper;
import br.com.challenge.ceptracker.usecase.ListarConsultasUseCase;
import io.swagger.v3.oas.annotations.Operation;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.data.domain.Sort.Direction.DESC;

@RestController
@RequestMapping("/api/v1/consultas")
public class ConsultaCepLogController {

    private final ListarConsultasUseCase listarConsultasUseCase;

    public ConsultaCepLogController(ListarConsultasUseCase listarConsultasUseCase) {
        this.listarConsultasUseCase = listarConsultasUseCase;
    }

    @Operation(summary = "Lista todo o histórico de consultas")
    @GetMapping
    public ResponseEntity<Page<ConsultaCepLogResponse>> listar(
            @ParameterObject @PageableDefault(size = 20, sort = "dataHoraConsulta", direction = DESC) Pageable pageable) {
        return ResponseEntity.ok(listarConsultasUseCase.findAll(pageable)
                .map(ConsultaCepLogMapper::toResponse));
    }

    @Operation(summary = "Lista histórico de consultas por CEP")
    @GetMapping("/{cep}")
    public ResponseEntity<Page<ConsultaCepLogResponse>> listarPorCep(
            @PathVariable String cep,
            @ParameterObject @PageableDefault(size = 20, sort = "dataHoraConsulta", direction = DESC) Pageable pageable) {
        return ResponseEntity.ok(listarConsultasUseCase.findByCep(cep, pageable)
                .map(ConsultaCepLogMapper::toResponse));
    }
}
