package com.aqpg.aqpg.controller;

import com.aqpg.aqpg.entity.Faculty;
import com.aqpg.aqpg.repository.FacultyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/faculty")
@CrossOrigin(origins = "http://localhost:5500") // Change if your frontend runs on another port
@RequiredArgsConstructor
public class FacultyController {

    private final FacultyRepository facultyRepository;

    // ✅ Faculty Login
    @PostMapping("/login")
    public ResponseEntity<?> facultyLogin(@RequestParam String email, @RequestParam String password) {
        Optional<Faculty> facultyOpt = facultyRepository.findByEmail(email);

        if (facultyOpt.isPresent()) {
            Faculty faculty = facultyOpt.get();

            if (faculty.getPassword().equals(password)) {
                return ResponseEntity.ok(faculty);
            } else {
                return ResponseEntity.badRequest().body("❌ Invalid password");
            }
        } else {
            return ResponseEntity.badRequest().body("❌ Faculty not found");
        }
    }

    // ✅ Get all Faculty list
    @GetMapping("/all")
    public ResponseEntity<?> getAllFaculty() {
        return ResponseEntity.ok(facultyRepository.findAll());
    }
}
