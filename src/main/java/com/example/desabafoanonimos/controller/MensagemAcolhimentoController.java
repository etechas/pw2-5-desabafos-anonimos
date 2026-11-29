package com.example.desabafoanonimos.controller;

import com.example.desabafoanonimos.enums.GrauUrgencia;
import com.example.desabafoanonimos.entity.MensagemAcolhimento;
import com.example.desabafoanonimos.repository.MensagemAcolhimentoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/acolhimento")
public class MensagemAcolhimentoController {

    @Autowired
    private MensagemAcolhimentoRepository repository;

    @GetMapping
    public ResponseEntity<List<MensagemAcolhimento>> listar() {
        return ResponseEntity.ok(repository.listarPorProcedure());
    }
    @GetMapping("/{id}")
    public ResponseEntity<MensagemAcolhimento> buscarPorId(@PathVariable Long id) {

        MensagemAcolhimento mensagem = repository.buscarPorIdPorProcedure(id);

        if (mensagem != null) {
            return ResponseEntity.ok(mensagem);
        }

        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<MensagemAcolhimento> cadastrar(
            @Valid @RequestBody MensagemAcolhimento mensagem) {

        mensagem.setDataEnvio(java.time.LocalDateTime.now());

        mensagem.setRespondida(false);

        String texto = mensagem.getConteudo().toLowerCase();

        if (texto.contains("urgente")
                || texto.contains("socorro")
                || texto.contains("crise")) {

            mensagem.setGrauUrgencia(GrauUrgencia.ALTA);

        } else if (texto.contains("ansiedade")
                || texto.contains("triste")
                || texto.contains("conflito")) {

            mensagem.setGrauUrgencia(GrauUrgencia.MEDIA);

        } else {

            mensagem.setGrauUrgencia(GrauUrgencia.BAIXA);
        }

        MensagemAcolhimento salva = repository.inserirPorProcedure(mensagem);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(salva);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {

        try {
            repository.excluirPorProcedure(id);
            return ResponseEntity.noContent().build();

        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/atender")
    public ResponseEntity<MensagemAcolhimento> atender(@PathVariable Long id) {

        MensagemAcolhimento mensagem = repository.atenderPorProcedure(id);

        if (mensagem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(mensagem);
    }
    @PutMapping("/{id}")
    public ResponseEntity<MensagemAcolhimento> atualizarUrgencia(
            @PathVariable Long id,
            @RequestBody GrauUrgencia grauUrgencia) {

        MensagemAcolhimento mensagem =
                repository.atualizarUrgenciaPorProcedure(id, grauUrgencia);

        if (mensagem == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(mensagem);
    }
}