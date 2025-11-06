package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.PaperQuestion;
import com.aqpg.aqpg.repository.PaperQuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaperQuestionService {
    private final PaperQuestionRepository paperQuestionRepository;

    public PaperQuestion addPaperQuestion(PaperQuestion pq) {
        return paperQuestionRepository.save(pq);
    }

    public List<PaperQuestion> getAllPaperQuestions() {
        return paperQuestionRepository.findAll();
    }
}
