package com.trabalho.demo.repository;

import com.trabalho.demo.entity.JustificativaAusencia;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JustificativaRepository
        extends JpaRepository<JustificativaAusencia, Long> {
}
