package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.entity.QuestionUsageLog;
import com.aqpg.aqpg.service.QuestionUsageLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
@RequiredArgsConstructor
public class QuestionUsageLogController {
    private final QuestionUsageLogService logService;

    @PostMapping("/add")
    public QuestionUsageLog addLog(@RequestBody QuestionUsageLog log) {
        return logService.addLog(log);
    }

    @GetMapping("/all")
    public List<QuestionUsageLog> getAllLogs() {
        return logService.getAllLogs();
    }
}
