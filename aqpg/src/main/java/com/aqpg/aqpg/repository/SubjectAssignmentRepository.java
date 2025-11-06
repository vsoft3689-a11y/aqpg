package com.aqpg.aqpg.repository;

import com.aqpg.aqpg.entity.SubjectAssignment;
import com.aqpg.aqpg.entity.Faculty;
import com.aqpg.aqpg.entity.Subject;
import com.aqpg.aqpg.entity.SubjectAssignment;
import com.aqpg.aqpg.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SubjectAssignmentRepository extends JpaRepository<SubjectAssignment, Long> {
    boolean existsByFacultyAndSubject(Faculty faculty, Subject subject);

    // ✅ Fetch all subjects assigned to a faculty
    @Query("SELECT sa.subject FROM SubjectAssignment sa WHERE sa.faculty = :faculty")
    List<Subject> findSubjectsByFaculty(@Param("faculty") User faculty);

}
