package com.trabalho.trabalho.controller;

import com.trabalho.trabalho.model.Produto;
import com.trabalho.trabalho.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsável pelo gerenciamento de produtos do cardápio.
 * 
 * Este controller implementa operações CRUD básicas para produtos.
 * Todos os endpoints requerem autenticação HTTP Basic.
 * 
 * @author Jefferson Alinco
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/produtos")
@RequiredArgsConstructor
@Tag(name = "Produtos", description = "API para gerenciamento de produtos do cardápio")
@SecurityRequirement(name = "basicAuth") // Requer autenticação para todos os endpoints
public class ProdutoController {
    
    // Injeção de dependência do service que contém a lógica de negócio
    private final ProdutoService produtoService;
    
    /**
     * Endpoint 2: Listar todos os produtos
     * 
     * Este endpoint retorna uma lista com todos os produtos cadastrados no sistema,
     * independente de estarem ativos ou não.
     * 
     * Exemplo de uso:
     * GET /api/produtos
     * 
     * Resposta: Lista de produtos com id, nome, descrição, preço, categoria e status
     * 
     * @return ResponseEntity contendo lista de produtos ou lista vazia
     */
    @GetMapping
    @Operation(summary = "Listar todos os produtos", description = "Retorna uma lista com todos os produtos cadastrados no cardápio")
    public ResponseEntity<List<Produto>> listarTodos() {
        // Chama o service para buscar todos os produtos do banco de dados
        List<Produto> produtos = produtoService.listarTodos();
        
        // Retorna status 200 (OK) com a lista de produtos
        return ResponseEntity.ok(produtos);
    }
    
    /**
     * Endpoint 3: Criar novo produto
     * 
     * Este endpoint permite cadastrar um novo produto no cardápio do restaurante.
     * O produto será salvo no banco de dados PostgreSQL.
     * 
     * Exemplo de uso:
     * POST /api/produtos
     * {
     *   "nome": "Hambúrguer Artesanal",
     *   "descricao": "Hambúrguer com carne artesanal, queijo, alface e tomate",
     *   "preco": 25.90,
     *   "categoria": "Prato Principal",
     *   "ativo": true
     * }
     * 
     * @param produto Objeto contendo os dados do produto (nome, descrição, preço, categoria, ativo)
     * @return ResponseEntity com o produto criado (incluindo o ID gerado) ou erro
     */
    @PostMapping
    @Operation(summary = "Criar novo produto", description = "Cadastra um novo produto no cardápio do restaurante")
    public ResponseEntity<Produto> criar(@RequestBody Produto produto) {
        try {
            // Chama o service para salvar o produto no banco de dados
            // O JPA vai gerar automaticamente um ID para o produto
            Produto novoProduto = produtoService.criar(produto);
            
            // Retorna status 201 (Created) com o produto criado
            return ResponseEntity.status(HttpStatus.CREATED).body(novoProduto);
        } catch (Exception e) {
            // Se houver erro na validação ou persistência, retorna 400 (Bad Request)
            return ResponseEntity.badRequest().build();
        }
    }
}
