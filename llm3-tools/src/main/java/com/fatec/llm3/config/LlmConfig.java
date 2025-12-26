package com.fatec.llm3.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.fatec.llm3.service.AssistenteSuporte;
import com.fatec.llm3.service.PedidoTools;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.service.AiServices;

@Configuration
public class LlmConfig {

    @Bean
    public AssistenteSuporte assistenteSuporte(ChatLanguageModel chatLanguageModel, PedidoTools pedidoTools) {
        return AiServices.builder(AssistenteSuporte.class)
                .chatLanguageModel(chatLanguageModel)
                .tools(pedidoTools)
                .build();
    }
}
