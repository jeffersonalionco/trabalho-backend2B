package com.trabalho.trabalho.repository;

// Aqui é onde o Usuario é mapeado para o banco de dados ou seja o banco de dados é o PostgreSQL
import com.trabalho.trabalho.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    Optional<Usuario> findByUsername(String username);
}

