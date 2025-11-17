package com.trabalho.trabalho.service;

import com.trabalho.trabalho.model.ItemPedido;
import com.trabalho.trabalho.model.Pedido;
import com.trabalho.trabalho.model.Produto;
import com.trabalho.trabalho.repository.PedidoRepository;
import com.trabalho.trabalho.repository.ProdutoRepository;
import com.trabalho.trabalho.repository.MesaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PedidoService {
    
    private final PedidoRepository pedidoRepository;
    private final ProdutoRepository produtoRepository;
    private final MesaRepository mesaRepository;
    
    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }
    
    public List<Pedido> listarPorStatus(String status) {
        return pedidoRepository.findByStatus(status);
    }
    
    public Optional<Pedido> buscarPorId(Long id) {
        return pedidoRepository.findById(id);
    }
    
    @Transactional
    public Pedido criar(Pedido pedido) {
        if (!mesaRepository.existsById(pedido.getMesa().getId())) {
            throw new RuntimeException("Mesa não encontrada");
        }
        pedido.setDataCriacao(LocalDateTime.now());
        return pedidoRepository.save(pedido);
    }
    
    @Transactional
    public Pedido adicionarItem(Long pedidoId, Long produtoId, Integer quantidade) {
        Pedido pedido = pedidoRepository.findById(pedidoId)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        
        if (!pedido.getStatus().equals("ABERTO")) {
            throw new RuntimeException("Não é possível adicionar itens a um pedido fechado");
        }
        
        Produto produto = produtoRepository.findById(produtoId)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
        
        ItemPedido item = new ItemPedido();
        item.setPedido(pedido);
        item.setProduto(produto);
        item.setQuantidade(quantidade);
        item.setPrecoUnitario(produto.getPreco());
        item.setSubtotal(produto.getPreco().multiply(BigDecimal.valueOf(quantidade)));
        
        pedido.getItens().add(item);
        calcularTotal(pedido);
        
        return pedidoRepository.save(pedido);
    }
    
    @Transactional
    public Pedido fecharPedido(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pedido não encontrado"));
        
        if (pedido.getStatus().equals("FECHADO")) {
            throw new RuntimeException("Pedido já está fechado");
        }
        
        pedido.setStatus("FECHADO");
        pedido.setDataFechamento(LocalDateTime.now());
        calcularTotal(pedido);
        
        return pedidoRepository.save(pedido);
    }
    
    @Transactional
    public void deletar(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new RuntimeException("Pedido não encontrado com id: " + id);
        }
        pedidoRepository.deleteById(id);
    }
    
    private void calcularTotal(Pedido pedido) {
        BigDecimal total = pedido.getItens().stream()
                .map(ItemPedido::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        pedido.setTotal(total);
    }
}

