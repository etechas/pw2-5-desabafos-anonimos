package com.example.desabafoanonimos.repository;

import com.example.desabafoanonimos.entity.MensagemAcolhimento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensagemAcolhimentoRepository extends
        JpaRepository<MensagemAcolhimento, Long>,
        MensagemAcolhimentoRepositoryCustom {

}