package com.etec.acolhimento.repository;

import com.etec.acolhimento.model.MensagemAcolhimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensagemAcolhimentoRepository extends JpaRepository<MensagemAcolhimento, Long> {
}