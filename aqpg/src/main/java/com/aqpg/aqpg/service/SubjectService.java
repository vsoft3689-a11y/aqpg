package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.Subject;
import com.aqpg.aqpg.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public Subject addSubject(Subject subject) {
        if (subjectRepository.existsBySubjectCode(subject.getSubjectCode())) {
            throw new RuntimeException("Subject code already exists!");
        }

        System.out.println("✅ Adding subject: " + subject.getSubjectName());
        return subjectRepository.save(subject);
    }

    public List<Subject> getAllSubjects() {
        return subjectRepository.findAll();
    }

    public void deleteSubject(Long id) {
        subjectRepository.deleteById(id);
    }
}
