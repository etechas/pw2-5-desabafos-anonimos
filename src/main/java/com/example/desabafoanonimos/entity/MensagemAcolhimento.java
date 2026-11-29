package com.example.desabafoanonimos.entity;

import com.example.desabafoanonimos.enums.GrauUrgencia;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "mensagem_acolhimento")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MensagemAcolhimento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O assunto é obrigatório")
    @Size(min = 5, max = 100)
    @Column(nullable = false, length = 100)
    private String assunto;

    @NotBlank(message = "O conteúdo é obrigatório")
    @Size(min = 10, max = 1000)
    @Column(nullable = false, length = 1000)
    private String conteudo;

    @NotBlank(message = "A turma de origem é obrigatória")
    @Column(name = "turma_origem", nullable = false, length = 50)
    private String turmaOrigem;

    @Enumerated(EnumType.STRING)
    @Column(name = "grau_urgencia", nullable = false, length = 10)
    private GrauUrgencia grauUrgencia;

    @Column(nullable = false)
    private Boolean respondida;

    @Column(name = "data_envio", nullable = false)
    private LocalDateTime dataEnvio;
}