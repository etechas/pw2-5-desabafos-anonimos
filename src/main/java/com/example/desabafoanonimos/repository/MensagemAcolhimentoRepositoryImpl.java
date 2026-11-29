package com.example.desabafoanonimos.repository;

import com.example.desabafoanonimos.entity.MensagemAcolhimento;
import com.example.desabafoanonimos.enums.GrauUrgencia;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MensagemAcolhimentoRepositoryImpl {

    @PersistenceContext
    private EntityManager entityManager;

    public List<MensagemAcolhimento> listarPorProcedure() {

        return entityManager
                .createNativeQuery(
                        "EXEC dbo.usp_listar_mensagens",
                        MensagemAcolhimento.class
                )
                .getResultList();
    }

    public MensagemAcolhimento buscarPorIdPorProcedure(Long id) {

        List<MensagemAcolhimento> resultado = entityManager
                .createNativeQuery(
                        "EXEC dbo.usp_buscar_mensagem @id = :id",
                        MensagemAcolhimento.class
                )
                .setParameter("id", id)
                .getResultList();

        if (resultado.isEmpty()) {
            return null;
        }

        return resultado.get(0);
    }

    public MensagemAcolhimento inserirPorProcedure(MensagemAcolhimento mensagem) {

        List<MensagemAcolhimento> resultado = entityManager
                .createNativeQuery(
                        "EXEC dbo.usp_inserir_mensagem "
                                + "@assunto = :assunto, "
                                + "@conteudo = :conteudo, "
                                + "@turma_origem = :turmaOrigem, "
                                + "@grau_urgencia = :grauUrgencia",
                        MensagemAcolhimento.class
                )
                .setParameter("assunto", mensagem.getAssunto())
                .setParameter("conteudo", mensagem.getConteudo())
                .setParameter("turmaOrigem", mensagem.getTurmaOrigem())
                .setParameter("grauUrgencia", mensagem.getGrauUrgencia().name())
                .getResultList();

        return resultado.get(0);
    }
    public void excluirPorProcedure(Long id) {

        entityManager
                .createNativeQuery(
                        "EXEC dbo.usp_excluir_mensagem @id = :id"
                )
                .setParameter("id", id)
                .executeUpdate();
    }
    public MensagemAcolhimento atenderPorProcedure(Long id) {

        List<MensagemAcolhimento> resultado = entityManager
                .createNativeQuery(
                        "EXEC dbo.usp_atender_mensagem @id = :id",
                        MensagemAcolhimento.class
                )
                .setParameter("id", id)
                .getResultList();

        if (resultado.isEmpty()) {
            return null;
        }

        return resultado.get(0);
    }
    public MensagemAcolhimento atualizarUrgenciaPorProcedure(
            Long id, GrauUrgencia grauUrgencia) {

        List<MensagemAcolhimento> resultado = entityManager
                .createNativeQuery(
                        "EXEC dbo.usp_atualizar_urgencia "
                                + "@id = :id, "
                                + "@grau_urgencia = :grauUrgencia",
                        MensagemAcolhimento.class
                )
                .setParameter("id", id)
                .setParameter("grauUrgencia", grauUrgencia.name())
                .getResultList();

        if (resultado.isEmpty()) {
            return null;
        }

        return resultado.get(0);
    }
}