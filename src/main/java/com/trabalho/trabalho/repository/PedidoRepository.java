package com.trabalho.trabalho.repository;

// Aqui é onde o Pedido é mapeado para o banco de dados ou seja o banco de dados é o PostgreSQL
import com.trabalho.trabalho.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByStatus(String status);
    List<Pedido> findByMesaId(Long mesaId);
    List<Pedido> findByDataCriacaoBetween(LocalDateTime inicio, LocalDateTime fim);
    List<Pedido> findByDataCriacaoBefore(LocalDateTime data);
}

