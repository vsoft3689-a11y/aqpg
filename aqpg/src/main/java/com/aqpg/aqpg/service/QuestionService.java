package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.*;
import com.aqpg.aqpg.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    // Add a question
    public Question addQuestion(Question question) {

        // For DESCRIPTIVE questions, remove MCQ options
        if (question.getQuestionType() == QuestionType.DESCRIPTIVE) {
            question.setOptionA(null);
            question.setOptionB(null);
            question.setOptionC(null);
            question.setOptionD(null);
            question.setCorrectAnswer(null);
        }

        // For BOTH, ensure empty strings if null to avoid DB errors
        if (question.getQuestionType() == QuestionType.BOTH) {
            question.setOptionA(question.getOptionA() == null ? "" : question.getOptionA());
            question.setOptionB(question.getOptionB() == null ? "" : question.getOptionB());
            question.setOptionC(question.getOptionC() == null ? "" : question.getOptionC());
            question.setOptionD(question.getOptionD() == null ? "" : question.getOptionD());
            question.setCorrectAnswer(question.getCorrectAnswer() == null ? "" : question.getCorrectAnswer());
        }

        return questionRepository.save(question);
    }

    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    public List<Question> getQuestionsBySubject(Long subjectId) {
        return questionRepository.findBySubject_SubjectId(subjectId);
    }

    public List<Question> getQuestionsByFaculty(Long facultyId) {
        return questionRepository.findByFaculty_Id(facultyId);
    }


}
