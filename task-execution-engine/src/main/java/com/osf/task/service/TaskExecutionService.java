package com.osf.task.service;

import com.osf.task.model.TaskItem;
import com.osf.task.repository.TaskItemRepository;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TaskExecutionService {

    private final TaskItemRepository repository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    public TaskExecutionService(TaskItemRepository repository, KafkaTemplate<String, String> kafkaTemplate) {
        this.repository = repository;
        this.kafkaTemplate = kafkaTemplate;
    }

    @Transactional
    public TaskItem createTask(TaskItem task) {
        TaskItem savedTask = repository.save(task);
        
        // Notificacion asincrona al bus de eventos de Kafka
        String payload = String.format("{\"eventId\": %d, \"action\": \"CREATED\", \"projectId\": %d}", 
                savedTask.getId(), savedTask.getProjectId());
        
        kafkaTemplate.send("task-events", savedTask.getId().toString(), payload);
        
        return savedTask;
    }
}
