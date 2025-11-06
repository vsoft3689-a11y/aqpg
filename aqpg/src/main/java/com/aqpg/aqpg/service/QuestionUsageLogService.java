package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.QuestionUsageLog;
import com.aqpg.aqpg.repository.QuestionUsageLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionUsageLogService {
    private final QuestionUsageLogRepository logRepository;

    public QuestionUsageLog addLog(QuestionUsageLog log) {
        return logRepository.save(log);
    }

    public List<QuestionUsageLog> getAllLogs() {
        return logRepository.findAll();
    }
}
