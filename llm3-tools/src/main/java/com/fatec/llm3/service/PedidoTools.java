package com.fatec.llm3.service;

import dev.langchain4j.agent.tool.P;
import dev.langchain4j.agent.tool.Tool;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Component;

import com.fatec.llm3.model.Pedido;

@Component
public class PedidoTools {
    private final Logger logger = LogManager.getLogger(this.getClass());
    private final PedidoRepository repository;

    public PedidoTools(PedidoRepository repository) {
        this.repository = repository;
    }

    @Tool("Consulta OBRIGATORIAMENTE o banco de dados H2 para obter o status REAL de um pedido. " +
            "Não invente status. Se não encontrar, retorne 'Não localizado'.")
    public String verificarStatusPedido(@P("O ID do pedido. Exemplo: ORD-101") String id) {
        String status = repository.findById(id).map(Pedido::getStatus).orElse("N/A");
        logger.info(">>>>>> Chamada de Tool - ID: {} | Resultado: {}", id, status);
        System.out.println(">>>>>> Chamada de Tool   - ID: " + id + " | Resultado: " + status);
        return status;
    }

    @Tool("Atualiza o status de um pedido no banco de dados para 'CANCELADO'")
    public String cancelarPedido(@P("O ID do pedido a ser cancelado") String id) {
        return repository.findById(id).map(p -> {
            p.setStatus("CANCELADO");
            repository.save(p);
            return "Pedido " + id + " cancelado com sucesso no banco H2.";
        }).orElse("Não foi possível cancelar: pedido inexistente.");
    }
}