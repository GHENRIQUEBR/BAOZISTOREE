package com.example.baozistoreee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.baozistoreee.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}