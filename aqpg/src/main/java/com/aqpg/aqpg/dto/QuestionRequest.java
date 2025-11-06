package com.aqpg.aqpg.dto;

import com.aqpg.aqpg.entity.Difficulty;
import com.aqpg.aqpg.entity.QuestionType;
import lombok.Data;

@Data
public class QuestionRequest {
    private Long subjectId;
    private String questionText;
    private String questionType; // "MCQ", "DESCRIPTIVE", "BOTH"
    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;
    private String correctAnswer;
    private Integer marks;
    private String difficulty; // "EASY", "MEDIUM", "HARD"
    private Long addedByUserId;
}
