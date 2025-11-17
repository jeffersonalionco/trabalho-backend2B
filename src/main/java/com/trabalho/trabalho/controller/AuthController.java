package com.trabalho.trabalho.controller;

import com.trabalho.trabalho.model.Usuario;
import com.trabalho.trabalho.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller responsável pela autenticação do sistema.
 * 
 * Este controller gerencia o registro de novos usuários no sistema.
 * A autenticação é feita via Spring Security usando HTTP Basic Authentication.
 * 
 * @author Jefferson Alinco
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Autenticação", description = "API para autenticação e registro de usuários")
public class AuthController {
    
    // Injeção de dependência do service que contém a lógica de negócio
    private final UsuarioService usuarioService;
    
    /**
     * Endpoint 1: Registro de novo usuário
     * 
     * Este endpoint permite criar uma nova conta de usuário no sistema.
     * A senha informada será automaticamente criptografada usando BCrypt
     * antes de ser salva no banco de dados.
     * 
     * Exemplo de uso:
     * POST /api/auth/registro
     * {
     *   "username": "admin",
     *   "password": "senha123",
     *   "role": "ADMIN"
     * }
     * 
     * @param usuario Objeto contendo username, password e role do usuário
     * @return ResponseEntity com o usuário criado (senha já criptografada) ou erro
     */
    @PostMapping("/registro")
    @Operation(summary = "Registrar novo usuário", description = "Cria uma nova conta de usuário no sistema. A senha será criptografada automaticamente.")
    public ResponseEntity<Usuario> registrar(@RequestBody Usuario usuario) {
        try {
            // Chama o service para criar o usuário
            // O service vai validar se o username já existe e criptografar a senha
            Usuario novoUsuario = usuarioService.criar(usuario);
            
            // Retorna status 201 (Created) com o usuário criado
            return ResponseEntity.status(HttpStatus.CREATED).body(novoUsuario);
        } catch (Exception e) {
            // Se houver erro (ex: username já existe), retorna 400 (Bad Request)
            return ResponseEntity.badRequest().build();
        }
    }
}
