package com.osf.analytics.service;

import com.osf.analytics.model.ProjectMetric;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TaskEventListenerService {

    // Almacenamiento concurrente en memoria para las metricas en tiempo real
    private final Map<Long, ProjectMetric> metricsMap = new ConcurrentHashMap<>();

    @KafkaListener(topics = "task-events", groupId = "analytics-group")
    public void consumeTaskEvent(String message) {
        System.out.println("====== EVENTO RECIBIDO DESDE KAFKA ======");
        System.out.println("Payload: " + message);
        System.out.println("=========================================");
        
        // Simulacion rapida de extraccion de datos (Id de proyecto)
        // En produccion se mapea a un DTO con ObjectMapper
        if (message.contains("\"projectId\":")) {
            try {
                String[] parts = message.split("\"projectId\":");
                String idStr = parts[1].replaceAll("[^0-9]", "");
                Long projectId = Long.parseLong(idStr);

                metricsMap.computeIfAbsent(projectId, k -> new ProjectMetric()).increment();
            } catch (Exception e) {
                System.err.println("Error procesando payload de evento: " + e.getMessage());
            }
        }
    }

    public Map<Long, ProjectMetric> getMetrics() {
        return metricsMap;
    }
}
