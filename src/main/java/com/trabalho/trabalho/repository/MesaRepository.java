package com.trabalho.trabalho.repository;

// Aqui é onde a Mesa é mapeado para o banco de dados ou seja o banco de dados é o PostgreSQL
import com.trabalho.trabalho.model.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {
    Optional<Mesa> findByNumero(Integer numero);
    List<Mesa> findByDisponivelTrue();
}

