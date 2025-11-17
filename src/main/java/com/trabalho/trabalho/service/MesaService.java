package com.trabalho.trabalho.service;

import com.trabalho.trabalho.model.Mesa;
import com.trabalho.trabalho.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MesaService {
    
    private final MesaRepository mesaRepository;
    
    public List<Mesa> listarTodas() {
        return mesaRepository.findAll();
    }
    
    public List<Mesa> listarDisponiveis() {
        return mesaRepository.findByDisponivelTrue();
    }
    
    public Optional<Mesa> buscarPorId(Long id) {
        return mesaRepository.findById(id);
    }
    
    @Transactional
    public Mesa criar(Mesa mesa) {
        if (mesaRepository.findByNumero(mesa.getNumero()).isPresent()) {
            throw new RuntimeException("Já existe uma mesa com o número: " + mesa.getNumero());
        }
        return mesaRepository.save(mesa);
    }
    
    @Transactional
    public Mesa atualizar(Long id, Mesa mesaAtualizada) {
        Mesa mesa = mesaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mesa não encontrada com id: " + id));
        
        mesa.setNumero(mesaAtualizada.getNumero());
        mesa.setCapacidade(mesaAtualizada.getCapacidade());
        mesa.setDisponivel(mesaAtualizada.getDisponivel());
        mesa.setDescricao(mesaAtualizada.getDescricao());
        
        return mesaRepository.save(mesa);
    }
    
    @Transactional
    public void deletar(Long id) {
        if (!mesaRepository.existsById(id)) {
            throw new RuntimeException("Mesa não encontrada com id: " + id);
        }
        mesaRepository.deleteById(id);
    }
}

