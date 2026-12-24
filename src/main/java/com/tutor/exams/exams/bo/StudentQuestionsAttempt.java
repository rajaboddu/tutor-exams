package com.tutor.exams.exams.bo;

import jakarta.persistence.*;

@Entity
@Table(name = "STUDENT_QUESTIONS_ATTEMPT")
public class StudentQuestionsAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "STUDENT_QUESTIONS_ATTEMPT_ID")
    private Long studentQuestionsAttemptId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "STUDENT_ATTEMPT_ID", nullable = false)
    private StudentAttempt studentAttempt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "QUESTION_ID", nullable = false)
    private Questions question;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "OPTION_ID", nullable = false)
    private Option option;

    public Long getStudentQuestionsAttemptId() {
        return studentQuestionsAttemptId;
    }

    public void setStudentQuestionsAttemptId(Long studentQuestionsAttemptId) {
        this.studentQuestionsAttemptId = studentQuestionsAttemptId;
    }

    public StudentAttempt getStudentAttempt() {
        return studentAttempt;
    }

    public void setStudentAttempt(StudentAttempt studentAttempt) {
        this.studentAttempt = studentAttempt;
    }

    public Questions getQuestion() {
        return question;
    }

    public void setQuestion(Questions question) {
        this.question = question;
    }

    public Option getOption() {
        return option;
    }

    public void setOption(Option option) {
        this.option = option;
    }
}
