package com.osf.intelligence.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
public class AiAnalysisService {

    private final ChatClient chatClient;

    @Value("${spring.ai.openai.api-key}")
    private String apiKey;

    public AiAnalysisService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public String analyzeAndBreakdownProject(String description) {
        // Escudo de contingencia para saltarse el llamado real a OpenAI en local
        if ("despliegue_local_mock_key".equals(apiKey) || apiKey == null || apiKey.trim().isEmpty()) {
            return """
            {
              "engineMode": "SIMULATED_DEVELOPMENT_MOCK",
              "aiRecommendation": "Estructura base detectada exitosamente.",
              "suggestedTasks": [
                { "id": 1, "taskName": "Configurar esqueleto del microservicio y dependencias Pom", "estimatedHours": 4 },
                { "id": 2, "taskName": "Establecer conexión persistente y migración de esquemas en PostgreSQL", "estimatedHours": 6 },
                { "id": 3, "taskName": "Mapear contratos REST y DTOs clave para integración con Gateway", "estimatedHours": 8 }
              ]
            }
            """;
        }

        String systemPrompt = """
            Eres un Arquitecto de Software Senior experto. 
            Analiza la siguiente idea de proyecto y genera un desglose ordenado en formato JSON
            que contenga las 3 tareas principales indispensables para iniciar el backend, 
            añadiendo una estimación de horas sugerida para cada una.
            """;

        try {
            return this.chatClient.prompt()
                    .system(systemPrompt)
                    .user(description)
                    .call()
                    .content();
        } catch (Exception e) {
            return "{\"engineMode\":\"ERROR_FALLBACK\",\"error\":\"" + e.getMessage() + "\"}";
        }
    }
}
