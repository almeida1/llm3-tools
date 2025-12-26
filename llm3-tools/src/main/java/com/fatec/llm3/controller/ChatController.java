package com.fatec.llm3.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fatec.llm3.service.AssistenteSuporte;

@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final AssistenteSuporte assistente;

    public ChatController(AssistenteSuporte assistente) {
        this.assistente = assistente;
    }

    @PostMapping
    public String chat(@RequestBody ChatMessage message) {
        // O LLM decidirá sozinho se precisa chamar verificarStatusPedido() ou
        // cancelarPedido()
        System.out.println(">>>>>> Mensagem recebida: " + message.mensagem());
        return assistente.perguntar(message.mensagem());
    }

    // Record para mapear o JSON recebido { "mensagem": "..." }
    public record ChatMessage(String mensagem) {
    }
}