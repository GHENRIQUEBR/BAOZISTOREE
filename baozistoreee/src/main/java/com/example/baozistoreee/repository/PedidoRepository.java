package com.example.baozistoreee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.baozistoreee.model.Pedido;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}