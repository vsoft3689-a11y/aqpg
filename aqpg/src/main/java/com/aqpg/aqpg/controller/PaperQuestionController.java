package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.entity.PaperQuestion;
import com.aqpg.aqpg.service.PaperQuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/paper-questions")
@RequiredArgsConstructor
public class PaperQuestionController {
    private final PaperQuestionService pqService;

    @PostMapping("/add")
    public PaperQuestion addPaperQuestion(@RequestBody PaperQuestion pq) {
        return pqService.addPaperQuestion(pq);
    }

    @GetMapping("/all")
    public List<PaperQuestion> getAllPaperQuestions() {
        return pqService.getAllPaperQuestions();
    }
}
