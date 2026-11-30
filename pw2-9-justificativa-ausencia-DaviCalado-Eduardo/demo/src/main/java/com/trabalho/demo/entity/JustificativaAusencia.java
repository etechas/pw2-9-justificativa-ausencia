package com.trabalho.demo.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "justificativa_ausencia")
@Getter
@Setter
public class JustificativaAusencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "A matrícula do aluno é obrigatória.")
    @Size(max = 20, message = "A matrícula deve ter no máximo 20 caracteres.")
    @Column(name = "matricula_aluno", nullable = false, length = 20)
    private String matriculaAluno;

    @NotBlank(message = "O motivo é obrigatório.")
    @Pattern(regexp = "SAUDE|TRABALHO|LUTO|OUTRO",
            message = "O motivo deve ser SAUDE, TRABALHO, LUTO ou OUTRO.")
    @Column(nullable = false, length = 20)
    private String motivo;

    @NotNull(message = "A data de início é obrigatória.")
    @Column(name = "data_inicio", nullable = false)
    private LocalDate dataInicio;

    @NotNull(message = "A quantidade de dias é obrigatória.")
    @Min(value = 1, message = "O afastamento deve ter no mínimo 1 dia.")
    @Max(value = 365, message = "O afastamento deve ter no máximo 365 dias.")
    @Column(name = "dias_afastamento", nullable = false)
    private Integer diasAfastamento;

    @Column(name = "data_fim", nullable = false)
    private LocalDate dataFim;

    @Column(nullable = false, length = 20)
    private String status;
}
