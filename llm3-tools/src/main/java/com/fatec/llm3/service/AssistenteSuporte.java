package com.fatec.llm3.service;

import dev.langchain4j.service.SystemMessage;

public interface AssistenteSuporte {
    @SystemMessage("""
            Você é um assistente de logística.
            Ao responder sobre pedidos, use exatamente o status retornado pela ferramenta.
            """)
    String perguntar(String mensagem);
}