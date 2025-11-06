package com.aqpg.aqpg.repository;

import com.aqpg.aqpg.entity.Question;
import com.aqpg.aqpg.entity.QuestionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {

    // Fetch questions by subject ID and question type
    List<Question> findBySubject_SubjectIdAndQuestionType(Long subjectId, QuestionType questionType);

    // Optional: fetch all questions by subject
    List<Question> findBySubject_SubjectId(Long subjectId);

    List<Question> findBySubject_SubjectIdAndQuestionTypeIn(Long subjectId, List<QuestionType> types);

//    List<Question> findByFaculty_FacultyId(Long facultyId);
//
    List<Question> findByFaculty_Id(Long facultyId);


}
