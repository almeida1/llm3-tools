package com.fatec.llm3.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Pedido {
    @Id
    private String id;
    private String status;
    private String cliente;

    public Pedido() {

    }

    public Pedido(String id, String status, String cliente) {
        this.id = id;
        this.status = status;
        this.cliente = cliente;
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}