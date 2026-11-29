package com.example.desabafoanonimos.repository;

import com.example.desabafoanonimos.entity.MensagemAcolhimento;
import com.example.desabafoanonimos.enums.GrauUrgencia;
import java.util.List;

public interface MensagemAcolhimentoRepositoryCustom {

    List<MensagemAcolhimento> listarPorProcedure();
    MensagemAcolhimento buscarPorIdPorProcedure(Long id);
    MensagemAcolhimento inserirPorProcedure(MensagemAcolhimento mensagem);
    void excluirPorProcedure(Long id);
    MensagemAcolhimento atenderPorProcedure(Long id);
    MensagemAcolhimento atualizarUrgenciaPorProcedure(Long id, GrauUrgencia grauUrgencia);
}