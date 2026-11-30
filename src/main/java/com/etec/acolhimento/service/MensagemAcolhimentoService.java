package com.etec.acolhimento.service;

import com.etec.acolhimento.model.MensagemAcolhimento;
import com.etec.acolhimento.repository.MensagemAcolhimentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MensagemAcolhimentoService {

    private final MensagemAcolhimentoRepository repository;

    public List<MensagemAcolhimento> listarTodas() {
        return repository.findAll();
    }

    public Optional<MensagemAcolhimento> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public MensagemAcolhimento cadastrarMensagem(MensagemAcolhimento mensagem) {
        mensagem.setDataEnvio(LocalDate.now());
        mensagem.setRespondida(0); // 0 representa não respondida conforme a procedure
        return repository.save(mensagem);
    }

    public MensagemAcolhimento marcarComoRespondida(Long id) {
        MensagemAcolhimento mensagem = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensagem não encontrada!"));
        mensagem.setRespondida(1); // 1 representa respondida
        return repository.save(mensagem);
    }

    public void deletarMensagem(Long id) {
        repository.deleteById(id);
    }
}