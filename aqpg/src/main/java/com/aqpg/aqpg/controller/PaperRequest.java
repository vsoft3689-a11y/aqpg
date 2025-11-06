package com.aqpg.aqpg.controller;

public class PaperRequest {
    private Long subjectId;
    private String examName;
    private int totalMarks;
    private int easyRatio;
    private int mediumRatio;
    private int hardRatio;
    private String questionType; // "MCQ", "SHORT", "BOTH"

    public Long getSubjectId() { return subjectId; }
    public void setSubjectId(Long subjectId) { this.subjectId = subjectId; }

    public String getExamName() { return examName; }
    public void setExamName(String examName) { this.examName = examName; }

    public int getTotalMarks() { return totalMarks; }
    public void setTotalMarks(int totalMarks) { this.totalMarks = totalMarks; }

    public int getEasyRatio() { return easyRatio; }
    public void setEasyRatio(int easyRatio) { this.easyRatio = easyRatio; }

    public int getMediumRatio() { return mediumRatio; }
    public void setMediumRatio(int mediumRatio) { this.mediumRatio = mediumRatio; }

    public int getHardRatio() { return hardRatio; }
    public void setHardRatio(int hardRatio) { this.hardRatio = hardRatio; }

    public String getQuestionType() { return questionType; }
    public void setQuestionType(String questionType) { this.questionType = questionType; }
}