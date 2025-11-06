package com.aqpg.aqpg.dto;
import java.util.List;

import lombok.Data;

@Data
public class PaperRequest {
    private Long subjectId;
    private Long facultyId;  // maps to User
    private String examName;
    private Integer totalMarks;
    private List<String> questions;

}
