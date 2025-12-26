package com.fatec.llm3.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.Repository;

import com.fatec.llm3.model.Pedido;

public interface PedidoRepository extends Repository<Pedido, String> {
    Optional<Pedido> findById(String id);

    Pedido save(Pedido pedido);

    void deleteById(String id);

    List<Pedido> findAll();

    boolean existsById(String id);

    Pedido getReferenceById(String id);
}
