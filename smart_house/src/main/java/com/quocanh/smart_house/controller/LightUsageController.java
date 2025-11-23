package com.quocanh.smart_house.controller;


import com.quocanh.smart_house.model.LightUsage;
import com.quocanh.smart_house.repository.LightUsageRepository;
import org.springframework.web.bind.annotation.*;
import com.quocanh.smart_house.repository.LightUsageRepository;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/lights")
public class LightUsageController {
    private final LightUsageRepository repo;

    public LightUsageController(LightUsageRepository repo) {
        this.repo = repo;
    }
    @GetMapping("/history")
    public List<LightUsage> getHistory(){
        return repo.findAll();
    }
    @PostMapping("/log")
    public LightUsage logAction(@RequestParam String action) {
        LightUsage usage = new LightUsage(LocalDateTime.now(),action);
        return repo.save(usage);
    }
}
