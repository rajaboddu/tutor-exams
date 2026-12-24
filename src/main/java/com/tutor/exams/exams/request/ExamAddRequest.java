package com.tutor.exams.exams.request;

import java.util.List;

public class ExamAddRequest {

    private Long examId;

    private String examName;

    private Long subjectId;

    private List<QuestionsAddRequest> questions;

    private Short examTimer;

    private Short totalMarks;

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public List<QuestionsAddRequest> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionsAddRequest> questions) {
        this.questions = questions;
    }

    public Long getSubjectId() {
        return subjectId;
    }

    public void setSubjectId(Long subjectId) {
        this.subjectId = subjectId;
    }

    public Short getExamTimer() {
        return examTimer;
    }

    public void setExamTimer(Short examTimer) {
        this.examTimer = examTimer;
    }

    public Short getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Short totalMarks) {
        this.totalMarks = totalMarks;
    }

}
