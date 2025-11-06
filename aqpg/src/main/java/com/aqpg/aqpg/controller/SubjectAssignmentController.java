
package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.service.SubjectAssignmentService;
import com.aqpg.aqpg.entity.Subject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

        import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/subject-assignment")
@CrossOrigin(origins = "http://localhost:5500") // ✅ change port if your frontend runs elsewhere
public class SubjectAssignmentController {

    @Autowired
    private SubjectAssignmentService subjectAssignmentService;

    @PostMapping("/assign")
    public ResponseEntity<Map<String, Object>> assignSubject(
            @RequestParam String facultyEmailOrUsername,
            @RequestParam String subjectName) {

        Map<String, Object> response = new HashMap<>();
        try {
            subjectAssignmentService.assignSubjectToFaculty(facultyEmailOrUsername, subjectName);
            response.put("success", true);
            response.put("message", "✅ Subject assigned successfully!");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            e.printStackTrace();
            response.put("success", false);
            response.put("message", "❌ Error: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }
    // ✅ Fetch subjects assigned to a faculty
    @GetMapping("/faculty/{facultyId}")
    public List<Subject> getSubjectsForFaculty(@PathVariable Long facultyId) {
        return subjectAssignmentService.getSubjectsByFacultyId(facultyId);
    }
}
