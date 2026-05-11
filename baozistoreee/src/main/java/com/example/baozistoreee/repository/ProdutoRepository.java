package com.example.baozistoreee.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.baozistoreee.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}