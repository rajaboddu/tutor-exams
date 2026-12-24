package com.tutor.exams.exams.response;

import java.util.Date;
import java.util.List;

public class ExamResponse {
    private Long examId;

    private String examName;

    private Date createdOn;

    private Long createdBy;

    private List<QuestionsResponse> questions;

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

    public Date getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(Date createdOn) {
        this.createdOn = createdOn;
    }

    public Long getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(Long createdBy) {
        this.createdBy = createdBy;
    }

    public List<QuestionsResponse> getQuestions() {
        return questions;
    }

    public void setQuestions(List<QuestionsResponse> questions) {
        this.questions = questions;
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
