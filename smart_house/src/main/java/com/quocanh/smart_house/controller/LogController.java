package com.quocanh.smart_house.controller;

import com.quocanh.smart_house.model.Log;
import com.quocanh.smart_house.service.LogService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@CrossOrigin(origins = "*")
public class LogController {

    private final LogService logService;

    public LogController(LogService logService) {
        this.logService = logService;
    }

    @PostMapping("/swipe")
    public Log swipeCard(@RequestParam String uid) {
        String note = "";
        boolean success = true;

        if (!logService.canSwipe(uid)) {
            success = false;
            note = "Quá 3 lần trong 3 phút";
        }

        return logService.createLog(uid, success, note);
    }

    @GetMapping
    public List<Log> getLogs() {
        return logService.getAllLogs();
    }
}
