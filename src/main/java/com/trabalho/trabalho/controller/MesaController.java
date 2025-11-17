package com.trabalho.trabalho.controller;

import com.trabalho.trabalho.model.Mesa;
import com.trabalho.trabalho.service.MesaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller responsável pelo gerenciamento de mesas do restaurante.
 * 
 * Este controller implementa operações básicas para gerenciar as mesas físicas
 * do restaurante. Todas as mesas são salvas no banco de dados PostgreSQL.
 * 
 * @author Jefferson Alinco
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/mesas")
@RequiredArgsConstructor
@Tag(name = "Mesas", description = "API para gerenciamento de mesas do restaurante")
@SecurityRequirement(name = "basicAuth") // Requer autenticação para todos os endpoints
public class MesaController {
    
    // Injeção de dependência do service que contém a lógica de negócio
    private final MesaService mesaService;
    
    /**
     * Endpoint 4: Listar todas as mesas
     * 
     * Este endpoint retorna uma lista com todas as mesas cadastradas no sistema,
     * mostrando informações como número da mesa, capacidade, disponibilidade e descrição.
     * 
     * Exemplo de uso:
     * GET /api/mesas
     * 
     * Resposta: Lista de mesas com id, numero, capacidade, disponivel e descricao
     * 
     * @return ResponseEntity contendo lista de mesas ou lista vazia
     */
    @GetMapping
    @Operation(summary = "Listar todas as mesas", description = "Retorna uma lista com todas as mesas cadastradas no restaurante")
    public ResponseEntity<List<Mesa>> listarTodas() {
        // Chama o service para buscar todas as mesas do banco de dados
        List<Mesa> mesas = mesaService.listarTodas();
        
        // Retorna status 200 (OK) com a lista de mesas
        return ResponseEntity.ok(mesas);
    }
    
    /**
     * Endpoint 5: Criar nova mesa
     * 
     * Este endpoint permite cadastrar uma nova mesa física no restaurante.
     * Cada mesa tem um número único, capacidade de pessoas e status de disponibilidade.
     * 
     * Exemplo de uso:
     * POST /api/mesas
     * {
     *   "numero": 1,
     *   "capacidade": 4,
     *   "disponivel": true,
     *   "descricao": "Mesa próxima à janela"
     * }
     * 
     * Observação: O sistema valida se já existe uma mesa com o mesmo número.
     * 
     * @param mesa Objeto contendo os dados da mesa (numero, capacidade, disponivel, descricao)
     * @return ResponseEntity com a mesa criada (incluindo o ID gerado) ou erro
     */
    @PostMapping
    @Operation(summary = "Criar nova mesa", description = "Cadastra uma nova mesa física no restaurante")
    public ResponseEntity<Mesa> criar(@RequestBody Mesa mesa) {
        try {
            // Chama o service para salvar a mesa no banco de dados
            // O service valida se já existe uma mesa com o mesmo número
            // O JPA vai gerar automaticamente um ID para a mesa
            Mesa novaMesa = mesaService.criar(mesa);
            
            // Retorna status 201 (Created) com a mesa criada
            return ResponseEntity.status(HttpStatus.CREATED).body(novaMesa);
        } catch (Exception e) {
            // Se houver erro (ex: número de mesa já existe), retorna 400 (Bad Request)
            return ResponseEntity.badRequest().build();
        }
    }
}
