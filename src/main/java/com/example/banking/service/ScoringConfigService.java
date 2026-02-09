package com.example.banking.service;

import com.example.banking.entities.ScoringConfig;
import com.example.banking.repository.ScoringConfigRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoringConfigService {
    @Autowired
    private ScoringConfigRepository scoringConfigRepository;

    public List<ScoringConfig> getAllConfigs() {
        return scoringConfigRepository.findAll();
    }

    public ScoringConfig saveConfig(ScoringConfig config) {
        return scoringConfigRepository.save(config);
    }

    public void deleteConfig(Long id) {
        scoringConfigRepository.deleteById(id);
    }
}
