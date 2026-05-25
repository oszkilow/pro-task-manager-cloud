package com.osf.intelligence.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class IntelligenceService {

    private final ChatClient chatClient;
    
    @Value("${spring.ai.openai.api-key}")
    private String apiKey;

    public IntelligenceService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String analyzeRequirements(String description) {
        // Si no hay llave real, devolvemos un JSON simulado en formato String para respetar el contrato del Controller
        if ("despliegue_local_mock_key".equals(apiKey) || apiKey.trim().isEmpty()) {
            return "{\"engineMode\":\"SIMULATED_DEVELOPMENT_MOCK\",\"aiRecommendation\":\"Análisis cognitivo completado. Estructura de Campos Formativos (NEM) integrada de manera predictiva en el flujo de trabajo.\"}";
        }

        try {
            return chatClient.prompt()
                    .user(description)
                    .call()
                    .content();
        } catch (Exception e) {
            return "{\"engineMode\":\"ERROR_FALLBACK\",\"error\":\"" + e.getMessage() + "\"}";
        }
    }
}
