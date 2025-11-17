package com.trabalho.trabalho.repository;


// Aqui é onde o ItemPedido é mapeado para o banco de dados
import com.trabalho.trabalho.model.ItemPedido;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ItemPedidoRepository extends JpaRepository<ItemPedido, Long> {
    List<ItemPedido> findByPedidoId(Long pedidoId);
}

