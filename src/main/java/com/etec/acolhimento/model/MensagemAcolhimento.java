package com.etec.acolhimento.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "mensagens_acolhimento")
public class MensagemAcolhimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String assunto;

    @Column(columnDefinition = "VARCHAR(MAX)")
    private String conteudo;

    @Column(name = "turma_origem")
    private String turmaOrigem;

    @Column(name = "grau_urgencia")
    private String grauUrgencia;

    private Integer respondida;

    @Column(name = "data_envio")
    private LocalDate dataEnvio;
}