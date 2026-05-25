package com.osf.intelligence.controller;

import com.osf.intelligence.dto.PromptRequest;
import com.osf.intelligence.service.AiAnalysisService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/intelligence")
public class NexusIntelligenceController {

    private final AiAnalysisService aiService;

    public NexusIntelligenceController(AiAnalysisService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/analyze")
    public ResponseEntity<String> generateTasksFromIdea(@RequestBody PromptRequest request) {
        String aiResponse = aiService.analyzeAndBreakdownProject(request.getProjectDescription());
        return ResponseEntity.ok(aiResponse);
    }
}
