package com.tutor.exams.exams.bo;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "STUDENT_ATTEMPT")
public class StudentAttempt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "STUDENT_ATTEMPT_ID")
    private Long studentAttemptId;

    @OneToMany(mappedBy = "studentAttempt", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<StudentQuestionsAttempt> studentQuestionsAttempts;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "EXAM_ID", nullable = false)
    private Exams exam;

    @Column(name = "ATTEMPTED_ON", nullable = false)
    private LocalDateTime attemptedOn;

    @Column(name = "STUDENT_ID", nullable = false)
    private Long studentId;

    public Long getStudentAttemptId() {
        return studentAttemptId;
    }

    public void setStudentAttemptId(Long studentAttemptId) {
        this.studentAttemptId = studentAttemptId;
    }

    public Exams getExam() {
        return exam;
    }

    public void setExam(Exams exam) {
        this.exam = exam;
    }

    public LocalDateTime getAttemptedOn() {
        return attemptedOn;
    }

    public void setAttemptedOn(LocalDateTime attemptedOn) {
        this.attemptedOn = attemptedOn;
    }

    public Long getStudentId() {
        return studentId;
    }

    public void setStudentId(Long studentId) {
        this.studentId = studentId;
    }

    public List<StudentQuestionsAttempt> getStudentQuestionsAttempts() {
        return studentQuestionsAttempts;
    }

    public void setStudentQuestionsAttempts(List<StudentQuestionsAttempt> studentQuestionsAttempts) {
        this.studentQuestionsAttempts = studentQuestionsAttempts;
    }
}
