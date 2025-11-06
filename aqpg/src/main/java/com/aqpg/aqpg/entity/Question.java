package com.aqpg.aqpg.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long questionId;

    @ManyToOne
    @JoinColumn(name = "subject_id", nullable = false)
    private Subject subject;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String questionText;

    @Column(nullable = true)
    private String optionA;

    @Column(nullable = true)
    private String optionB;

    @Column(nullable = true)
    private String optionC;

    @Column(nullable = true)
    private String optionD;

    @Column(nullable = true)
    private String correctAnswer;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuestionType questionType;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    @Column(nullable = false)
    private Integer marks;

    @ManyToOne
    @JoinColumn(name = "added_by", nullable = false)
    @OnDelete(action = OnDeleteAction.CASCADE)
    private User addedBy;

    @ManyToOne
    @JoinColumn(name = "faculty_id", nullable = true)
    private Faculty faculty;

    private LocalDateTime createdAt = LocalDateTime.now();
}
