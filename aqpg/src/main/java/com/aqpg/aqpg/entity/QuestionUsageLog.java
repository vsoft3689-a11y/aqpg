package com.aqpg.aqpg.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "question_usage_log")
public class QuestionUsageLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long logId;

    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;

    @ManyToOne
    @JoinColumn(name = "used_in_paper")
    private Paper usedInPaper;

    private LocalDateTime usedOn = LocalDateTime.now();
}
