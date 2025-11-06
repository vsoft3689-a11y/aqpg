package com.aqpg.aqpg.service;

import com.aqpg.aqpg.entity.*;
import com.aqpg.aqpg.repository.PaperRepository;
import com.aqpg.aqpg.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PaperService {

    private final PaperRepository paperRepository;
    private final QuestionRepository questionRepository;

    public Paper addPaper(Paper paper) {
        List<Question> questions;

        // Fetch questions based on type
        if (paper.getQuestionType() == QuestionType.BOTH) {
            questions = questionRepository.findBySubject_SubjectIdAndQuestionTypeIn(
                    paper.getSubject().getSubjectId(),
                    List.of(QuestionType.MCQ, QuestionType.DESCRIPTIVE)
            );
        } else {
            questions = questionRepository.findBySubject_SubjectIdAndQuestionType(
                    paper.getSubject().getSubjectId(),
                    paper.getQuestionType()
            );
        }

        List<PaperQuestion> paperQuestions = questions.stream().map(q -> {
            PaperQuestion pq = new PaperQuestion();
            pq.setPaper(paper);
            pq.setQuestion(q);
            return pq;
        }).toList();

        paper.setPaperQuestions(paperQuestions);
        return paperRepository.save(paper);
    }

    public Paper getPaperById(Long id) {
        return paperRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paper not found"));
    }

    public List<Paper> getAllPapers() {
        return paperRepository.findAll();
    }

    // ===== PDF Generation =====
    public ByteArrayOutputStream generatePDF(Paper paper) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        Document doc = new Document();
        PdfWriter.getInstance(doc, out);
        doc.open();

        // ✅ Correct field names
        doc.add(new Paragraph("Subject: " + paper.getSubject().getSubjectName()));
        doc.add(new Paragraph("Exam Name: " + paper.getExamName()));
        doc.add(new Paragraph("Total Marks: " + paper.getTotalMarks()));
        doc.add(new Paragraph("Question Type: " + paper.getQuestionType()));
        doc.add(new Paragraph("\n"));

        int i = 1;
        for (PaperQuestion pq : paper.getPaperQuestions()) {
            Question q = pq.getQuestion();
            String label = "[" + q.getQuestionType() + "]";
            doc.add(new Paragraph(i++ + ". " + label + " " + q.getQuestionText() + " [" +
                    (q.getMarks() != null ? q.getMarks() : 0) + " Marks]"));

            // Show MCQ options if question is MCQ
            if (q.getQuestionType() == QuestionType.MCQ) {
                if (q.getOptionA() != null && !q.getOptionA().isEmpty()) doc.add(new Paragraph("   a) " + q.getOptionA()));
                if (q.getOptionB() != null && !q.getOptionB().isEmpty()) doc.add(new Paragraph("   b) " + q.getOptionB()));
                if (q.getOptionC() != null && !q.getOptionC().isEmpty()) doc.add(new Paragraph("   c) " + q.getOptionC()));
                if (q.getOptionD() != null && !q.getOptionD().isEmpty()) doc.add(new Paragraph("   d) " + q.getOptionD()));
            }

            doc.add(new Paragraph("\n"));
        }

        doc.close();
        return out;
    }

    // ===== DOCX Generation =====
    public ByteArrayOutputStream generateDOCX(Paper paper) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        XWPFDocument doc = new XWPFDocument();

        // ✅ Use correct subject name field
        doc.createParagraph().createRun().setText("Subject: " + paper.getSubject().getSubjectName());
        doc.createParagraph().createRun().setText("Exam Name: " + paper.getExamName());
        doc.createParagraph().createRun().setText("Total Marks: " + paper.getTotalMarks());
        doc.createParagraph().createRun().setText("Question Type: " + paper.getQuestionType());
        doc.createParagraph().createRun().setText("\n");

        int i = 1;
        for (PaperQuestion pq : paper.getPaperQuestions()) {
            Question q = pq.getQuestion();
            String label = "[" + q.getQuestionType() + "]";
            doc.createParagraph().createRun().setText(i++ + ". " + label + " " + q.getQuestionText() +
                    " [" + (q.getMarks() != null ? q.getMarks() : 0) + " Marks]");

            if (q.getQuestionType() == QuestionType.MCQ) {
                if (q.getOptionA() != null && !q.getOptionA().isEmpty()) doc.createParagraph().createRun().setText("   a) " + q.getOptionA());
                if (q.getOptionB() != null && !q.getOptionB().isEmpty()) doc.createParagraph().createRun().setText("   b) " + q.getOptionB());
                if (q.getOptionC() != null && !q.getOptionC().isEmpty()) doc.createParagraph().createRun().setText("   c) " + q.getOptionC());
                if (q.getOptionD() != null && !q.getOptionD().isEmpty()) doc.createParagraph().createRun().setText("   d) " + q.getOptionD());
            }

            doc.createParagraph().createRun().setText("\n");
        }

        doc.write(out);
        doc.close();
        return out;
    }
}
