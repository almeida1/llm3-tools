package com.fatec.llm3.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.fatec.llm3.model.Pedido;

@Component
public class DataLoader implements CommandLineRunner {

    private final PedidoRepository repository;

    public DataLoader(PedidoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) {
        repository.save(new Pedido("ORD-101", "PENDENTE", "João Silva"));
        repository.save(new Pedido("ORD-102", "ENVIADO", "Maria Oliveira"));
        repository.save(new Pedido("ORD-103", "ENTREGUE", "Carlos Souza"));
        repository.save(new Pedido("ORD-104", "EXTRAVIADO", "Ana Costa"));
        repository.save(new Pedido("ORD-105", "AGUARDANDO_PAGAMENTO", "Roberto Brás"));

        System.out.println(">>> Banco H2 carregado com pedidos de teste!");
    }
}