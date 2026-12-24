package com.tutor.exams.exams.request;

import java.util.List;

public class StudentAttemptRequest {

    private Long examId;

    private Long studentId;

    private List<StudentAnswerRequest> answers;

    public Long getExamId() {
        return examId;
    }

    public void setExamId(Long examId) {
        this.examId = examId;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public List<StudentAnswerRequest> getAnswers() {
        return answers;
    }

    public void setAnswers(List<StudentAnswerRequest> answers) {
        this.answers = answers;
    }

}
