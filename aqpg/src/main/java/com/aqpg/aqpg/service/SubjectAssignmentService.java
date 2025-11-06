package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.*;
import com.aqpg.aqpg.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectAssignmentService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private SubjectAssignmentRepository subjectAssignmentRepository;

    // Assign subject to faculty safely
    public String assignSubjectToFaculty(String facultyEmailOrUsername, String subjectName) {
        // 1️⃣ Find faculty by email or username
        User faculty = userRepository.findByEmailOrUsername(facultyEmailOrUsername, facultyEmailOrUsername)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));

        if (faculty.getRole() != Role.FACULTY) {
            throw new RuntimeException("User is not a faculty member");
        }

        // 2️⃣ Find existing subject or create new (with required fields)
        Subject subject = subjectRepository.findBySubjectName(subjectName)
                .orElseGet(() -> {
                    Subject newSubject = new Subject();
                    newSubject.setSubjectName(subjectName);
                    newSubject.setDepartment("General");             // non-null
                    newSubject.setSubjectCode(generateSubjectCode(subjectName)); // non-null + unique
                    return subjectRepository.save(newSubject);      // ensures subject_id exists
                });

        // 3️⃣ Create subject assignment
        SubjectAssignment assignment = new SubjectAssignment();
        assignment.setFaculty(faculty);
        assignment.setSubject(subject);

        subjectAssignmentRepository.save(assignment);

        return "Subject '" + subjectName + "' assigned to " + faculty.getName();
    }

    // Helper to generate a unique subject code
    private String generateSubjectCode(String name) {
        return name.substring(0, Math.min(4, name.length())).toUpperCase()
                + System.currentTimeMillis() % 1000;
    }

    public List<Subject> getSubjectsByFacultyId(Long facultyId) {
        User faculty = userRepository.findById(facultyId)
                .orElseThrow(() -> new RuntimeException("Faculty not found"));
        return subjectAssignmentRepository.findSubjectsByFaculty(faculty);
    }
}
