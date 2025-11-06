package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.dto.QuestionRequest;
import com.aqpg.aqpg.entity.*;
import com.aqpg.aqpg.repository.SubjectRepository;
import com.aqpg.aqpg.repository.UserRepository;
import com.aqpg.aqpg.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;
    private final SubjectRepository subjectRepository;
    private final UserRepository userRepository;

    @PostMapping("/add")
    public Question addQuestion(@RequestBody QuestionRequest request) {
        Question question = new Question();

        question.setQuestionText(request.getQuestionText());
        question.setMarks(request.getMarks());
        question.setDifficulty(Difficulty.valueOf(request.getDifficulty().toUpperCase()));
        question.setQuestionType(QuestionType.valueOf(request.getQuestionType().toUpperCase()));

        // Set MCQ fields if applicable
        if (question.getQuestionType() == QuestionType.MCQ || question.getQuestionType() == QuestionType.BOTH) {
            question.setOptionA(request.getOptionA());
            question.setOptionB(request.getOptionB());
            question.setOptionC(request.getOptionC());
            question.setOptionD(request.getOptionD());
            question.setCorrectAnswer(request.getCorrectAnswer());
        }

        // ✅ Fetch subject from DB
        Subject subject = subjectRepository.findById(request.getSubjectId())
                .orElseThrow(() -> new RuntimeException("Subject not found"));
        question.setSubject(subject);

        // ✅ Fetch user from DB
        User user = userRepository.findById(request.getAddedByUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));
        question.setAddedBy(user);

        return questionService.addQuestion(question);
    }
}
