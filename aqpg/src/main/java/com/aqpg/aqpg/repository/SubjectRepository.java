package com.aqpg.aqpg.repository;

import com.aqpg.aqpg.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
//    Optional<Subject> findByNameIgnoreCase(String name);
Optional<Subject> findBySubjectNameIgnoreCase(String subjectName);
    Optional<Subject> findBySubjectName(String subjectName);

    // ✅ add this method to fix the error
    boolean existsBySubjectCode(String subjectCode);

}
