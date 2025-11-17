package com.trabalho.trabalho.controller;

import com.trabalho.trabalho.model.Pedido;
import com.trabalho.trabalho.service.PedidoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controller responsável pelo gerenciamento de pedidos (comandas) do restaurante.
 * 
 * Este controller gerencia o ciclo de vida completo de um pedido:
 * 1. Criação do pedido associado a uma mesa
 * 2. Adição de itens (produtos) ao pedido
 * 3. Fechamento do pedido com cálculo do total
 * 
 * Todos os endpoints requerem autenticação HTTP Basic.
 * 
 * @author Jefferson Alinco
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
@Tag(name = "Pedidos", description = "API para gerenciamento de pedidos/comandas")
@SecurityRequirement(name = "basicAuth") // Requer autenticação para todos os endpoints
public class PedidoController {
    
    // Injeção de dependência do service que contém a lógica de negócio
    private final PedidoService pedidoService;
    
    /**
     * Endpoint 6: Criar novo pedido (comanda)
     * 
     * Este endpoint cria uma nova comanda/pedido associada a uma mesa.
     * O pedido é criado com status "ABERTO" e total inicial de R$ 0,00.
     * 
     * Exemplo de uso:
     * POST /api/pedidos
     * {
     *   "mesa": {
     *     "id": 1
     *   },
     *   "status": "ABERTO"
     * }
     * 
     * Observação: É necessário que a mesa já esteja cadastrada no sistema.
     * O ID do pedido retornado será necessário para adicionar itens depois.
     * 
     * @param pedido Objeto contendo a referência à mesa e status inicial
     * @return ResponseEntity com o pedido criado (incluindo ID e data de criação) ou erro
     */
    @PostMapping
    @Operation(summary = "Criar novo pedido", description = "Cria uma nova comanda/pedido associada a uma mesa. O pedido inicia com status ABERTO e total R$ 0,00.")
    public ResponseEntity<Pedido> criar(@RequestBody Pedido pedido) {
        try {
            // Chama o service para criar o pedido no banco de dados
            // O service valida se a mesa existe e define a data de criação automaticamente
            Pedido novoPedido = pedidoService.criar(pedido);
            
            // Retorna status 201 (Created) com o pedido criado
            return ResponseEntity.status(HttpStatus.CREATED).body(novoPedido);
        } catch (Exception e) {
            // Se houver erro (ex: mesa não encontrada), retorna 400 (Bad Request)
            return ResponseEntity.badRequest().build();
        }
    }
    
    /**
     * Endpoint 7: Adicionar item ao pedido
     * 
     * Este endpoint adiciona um produto ao pedido especificado.
     * O sistema calcula automaticamente o subtotal (preço unitário × quantidade)
     * e atualiza o total do pedido.
     * 
     * Exemplo de uso:
     * POST /api/pedidos/1/itens
     * {
     *   "produtoId": 1,
     *   "quantidade": 2
     * }
     * 
     * Observação: 
     * - Só é possível adicionar itens a pedidos com status "ABERTO"
     * - O produto deve estar cadastrado e ativo no sistema
     * - O total do pedido é recalculado automaticamente
     * 
     * @param pedidoId ID do pedido ao qual o item será adicionado
     * @param request Objeto contendo produtoId e quantidade
     * @return ResponseEntity com o pedido atualizado (incluindo o novo item e total recalculado) ou erro
     */
    @PostMapping("/{pedidoId}/itens")
    @Operation(summary = "Adicionar item ao pedido", description = "Adiciona um produto ao pedido. O total é calculado automaticamente.")
    public ResponseEntity<Pedido> adicionarItem(
            @PathVariable Long pedidoId,
            @RequestBody Map<String, Object> request) {
        try {
            // Extrai o produtoId e quantidade do corpo da requisição
            Long produtoId = Long.valueOf(request.get("produtoId").toString());
            Integer quantidade = Integer.valueOf(request.get("quantidade").toString());
            
            // Chama o service para adicionar o item ao pedido
            // O service valida se o pedido está aberto, se o produto existe,
            // calcula o subtotal e atualiza o total do pedido
            Pedido pedido = pedidoService.adicionarItem(pedidoId, produtoId, quantidade);
            
            // Retorna status 200 (OK) com o pedido atualizado
            return ResponseEntity.ok(pedido);
        } catch (Exception e) {
            // Se houver erro (ex: pedido fechado, produto não encontrado), retorna 400 (Bad Request)
            return ResponseEntity.badRequest().build();
        }
    }
    
}
