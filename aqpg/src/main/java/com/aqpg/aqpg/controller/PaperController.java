package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.entity.Paper;
import com.aqpg.aqpg.entity.QuestionType;
import com.aqpg.aqpg.entity.Subject;
import com.aqpg.aqpg.entity.Faculty;
import com.aqpg.aqpg.repository.SubjectRepository;
import com.aqpg.aqpg.repository.FacultyRepository;
import com.aqpg.aqpg.service.PaperService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/papers")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PaperController {

    private final PaperService paperService;
    private final SubjectRepository subjectRepository;
    private final FacultyRepository facultyRepository;

    @PostMapping("/add")
    public ResponseEntity<?> addPaper(@RequestBody Map<String, Object> payload) {
        try {
            Long subjectId = Long.valueOf(payload.get("subjectId").toString());
            Long facultyId = Long.valueOf(payload.get("facultyId").toString());
            String examName = payload.get("examName").toString();
            Integer totalMarks = Integer.valueOf(payload.get("totalMarks").toString());
            String questionTypeStr = payload.get("questionType").toString();

            QuestionType questionType = QuestionType.valueOf(questionTypeStr.toUpperCase());

            Subject subject = subjectRepository.findById(subjectId)
                    .orElseThrow(() -> new RuntimeException("Subject not found"));
            Faculty faculty = facultyRepository.findById(facultyId)
                    .orElseThrow(() -> new RuntimeException("Faculty not found"));

            Paper paper = new Paper();
            paper.setSubject(subject);
            paper.setCreatedBy(faculty); // ✅ Correct method
            paper.setExamName(examName);
            paper.setTotalMarks(totalMarks);
            paper.setQuestionType(questionType);

            Paper savedPaper = paperService.addPaper(paper);

            // ✅ Response map
            Map<String, Object> response = new HashMap<>();
            response.put("paperId", savedPaper.getPaperId());
            response.put("examName", savedPaper.getExamName());
//            response.put("subjectId", subject.getSubjectId());
//            response.put("subjectName", subject.getName());

            response.put("subjectId", subject.getSubjectId());
            response.put("subjectName", subject.getSubjectName());
            response.put("totalMarks", savedPaper.getTotalMarks());
            response.put("questionType", savedPaper.getQuestionType().toString());
            response.put("createdBy", faculty.getName());

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("success", false, "message", e.getMessage()));
        }
    }

    @GetMapping("/all")
    public List<Paper> getAllPapers() {
        return paperService.getAllPapers();
    }

    @GetMapping("/{id}/export")
    public ResponseEntity<byte[]> exportPaper(@PathVariable Long id,
                                              @RequestParam String format) {
        try {
            Paper paper = paperService.getPaperById(id);
            byte[] data;

            if ("docx".equalsIgnoreCase(format)) {
                data = paperService.generateDOCX(paper).toByteArray();
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + paper.getExamName() + ".docx")
                        .contentType(MediaType.APPLICATION_OCTET_STREAM)
                        .body(data);
            } else {
                data = paperService.generatePDF(paper).toByteArray();
                return ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + paper.getExamName() + ".pdf")
                        .contentType(MediaType.APPLICATION_PDF)
                        .body(data);
            }
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(e.getMessage().getBytes());
        }
    }






}
