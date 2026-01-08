package com.fatec.llm3;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Tool Augumented Generation - TAg - adequada para dados estruturados (pedidos,
 * saldos, status)
 * nao emprega os mecanismos de recuperacao e filtragem que definem uma
 * arquitetura hibrida por exemplo.
 */
@SpringBootApplication
public class Llm3ToolsApplication {

	public static void main(String[] args) {
		SpringApplication.run(Llm3ToolsApplication.class, args);
	}

}
