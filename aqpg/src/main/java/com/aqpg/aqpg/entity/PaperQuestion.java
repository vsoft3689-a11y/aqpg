package com.aqpg.aqpg.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "paper_questions")
public class PaperQuestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "paper_id")

    private Paper paper;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    private Integer sequenceNo;





}
