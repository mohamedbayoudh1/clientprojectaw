package com.example.banking.controllers;

import com.example.banking.entities.ScoringConfig;
import com.example.banking.service.ScoringConfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/scoring-config")
public class ScoringConfigController {
    @Autowired
    private ScoringConfigService scoringConfigService;

    @GetMapping
    public List<ScoringConfig> getAllConfigs() {
        return scoringConfigService.getAllConfigs();
    }

    @PostMapping
    public ScoringConfig saveConfig(@RequestBody ScoringConfig config) {
        return scoringConfigService.saveConfig(config);
    }

    @DeleteMapping("/{id}")
    public void deleteConfig(@PathVariable Long id) {
        scoringConfigService.deleteConfig(id);
    }
}

