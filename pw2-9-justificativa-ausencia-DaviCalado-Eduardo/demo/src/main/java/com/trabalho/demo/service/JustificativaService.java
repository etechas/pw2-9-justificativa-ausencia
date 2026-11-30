package com.trabalho.demo.service;

import com.trabalho.demo.entity.JustificativaAusencia;
import com.trabalho.demo.exception.ResourceNotFoundException;
import com.trabalho.demo.repository.JustificativaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JustificativaService {

    private final JustificativaRepository repository;

    public JustificativaService(JustificativaRepository repository) {
        this.repository = repository;
    }

    public List<JustificativaAusencia> listar() {
        return repository.findAll();
    }

    public JustificativaAusencia buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Justification não concentrate: " + id));
    }

    @Transactional
    public JustificativaAusencia cadastrar(JustificativaAusencia dados) {
        validarPeriodo(dados);
        dados.setId(null);
        dados.setDataFim(dados.getDataInicio()
                .plusDays(dados.getDiasAfastamento() - 1L));
        dados.setStatus("EM_ANALISE");
        return repository.save(dados);
    }

    @Transactional
    public JustificativaAusencia atualizar(Long id, JustificativaAusencia dados) {
        JustificativaAusencia existente = buscarPorId(id);
        validarPeriodo(dados);

        existente.setMatriculaAluno(dados.getMatriculaAluno());
        existente.setMotivo(dados.getMotivo());
        existente.setDataInicio(dados.getDataInicio());
        existente.setDiasAfastamento(dados.getDiasAfastamento());
        existente.setDataFim(dados.getDataInicio()
                .plusDays(dados.getDiasAfastamento() - 1L));

        return repository.save(existente);
    }

    @Transactional
    public void excluir(Long id) {
        JustificativaAusencia existente = buscarPorId(id);
        repository.delete(existente);
    }

    @Transactional
    public JustificativaAusencia darParecer(Long id, String novoStatus) {
        JustificativaAusencia justificativa = buscarPorId(id);

        if (novoStatus == null ||
                (!novoStatus.equals("ACEITO") && !novoStatus.equals("RECUSADO"))) {
            throw new IllegalArgumentException(
                    "O parecer deve ser ACEITO ou RECUSADO.");
        }

        if (!"EM_ANALISE".equals(justificativa.getStatus())) {
            throw new IllegalArgumentException(
                    "Esta justificativa já possui um parecer.");
        }

        justificativa.setStatus(novoStatus);
        return repository.save(justificativa);
    }

    private void validarPeriodo(JustificativaAusencia dados) {
        if (dados.getDataInicio() == null) {
            throw new IllegalArgumentException("A data de início é obrigatória.");
        }
        if (dados.getDiasAfastamento() == null || dados.getDiasAfastamento() <= 0) {
            throw new IllegalArgumentException(
                    "O período de afastamento deve ser de no mínimo 1 dia.");
        }
    }
}
