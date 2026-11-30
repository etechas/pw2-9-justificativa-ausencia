package com.trabalho.demo.controller;

import com.trabalho.demo.entity.JustificativaAusencia;
import com.trabalho.demo.service.JustificativaService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/justificativas")
@Validated
public class JustificativaController {

    private final JustificativaService service;

    public JustificativaController(JustificativaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<JustificativaAusencia>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<JustificativaAusencia> buscar(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<JustificativaAusencia> cadastrar(
            @Valid @RequestBody JustificativaAusencia justificativa) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.cadastrar(justificativa));
    }

    @PutMapping("/{id}")
    public ResponseEntity<JustificativaAusencia> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody JustificativaAusencia dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        service.excluir(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/parecer")
    public ResponseEntity<JustificativaAusencia> parecer(
            @PathVariable Long id,
            @RequestBody ParecerRequest request) {
        return ResponseEntity.ok(service.darParecer(id, request.status()));
    }

    public record ParecerRequest(
            @NotBlank(message = "O status é obrigatório.")
            @Pattern(regexp = "ACEITO|RECUSADO",
                    message = "O status deve ser ACEITO ou RECUSADO.")
            String status) {
    }
}
