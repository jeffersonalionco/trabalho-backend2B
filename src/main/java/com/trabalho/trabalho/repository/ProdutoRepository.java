package com.trabalho.trabalho.repository;

// Aqui é onde o Produto é mapeado para o banco de dados ou seja o banco de dados é o PostgreSQL
import com.trabalho.trabalho.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {
    List<Produto> findByAtivoTrue();
    List<Produto> findByCategoria(String categoria);
}

