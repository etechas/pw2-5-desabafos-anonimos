package com.etec.acolhimento.controller;

import com.etec.acolhimento.model.MensagemAcolhimento;
import com.etec.acolhimento.service.MensagemAcolhimentoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/acolhimento")
@RequiredArgsConstructor
public class MensagemAcolhimentoController {

    private final MensagemAcolhimentoService service;

    @GetMapping
    public List<MensagemAcolhimento> listarMensagens() {
        return service.listarTodas();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MensagemAcolhimento> buscarPorId(@PathVariable Long id) {
        return service.buscarPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public MensagemAcolhimento criarMensagem(@RequestBody MensagemAcolhimento mensagem) {
        return service.cadastrarMensagem(mensagem);
    }

    @PatchMapping("/{id}/responder")
    public ResponseEntity<MensagemAcolhimento> responderMensagem(@PathVariable Long id) {
        try {
            MensagemAcolhimento atualizada = service.marcarComoRespondida(id);
            return ResponseEntity.ok(atualizada);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarMensagem(@PathVariable Long id) {
        service.deletarMensagem(id);
        return ResponseEntity.noContent().build();
    }
}