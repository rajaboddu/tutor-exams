package com.tutor.exams.exams.bo;

import jakarta.persistence.*;

@Entity
@Table(name = "STUDENT_MARKS")
public class StudentMarks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "STUDENT_MARKS_ID")
    private Long studentMarksId;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "STUDENT_ATTEMPT_ID", nullable = false, unique = true)
    private StudentAttempt studentAttempt;

    @Column(name = "MARKS_OBTAINED", nullable = false)
    private Short marksObtained;

    public Long getStudentMarksId() {
        return studentMarksId;
    }

    public void setStudentMarksId(Long studentMarksId) {
        this.studentMarksId = studentMarksId;
    }

    public StudentAttempt getStudentAttempt() {
        return studentAttempt;
    }

    public void setStudentAttempt(StudentAttempt studentAttempt) {
        this.studentAttempt = studentAttempt;
    }

    public Short getMarksObtained() {
        return marksObtained;
    }

    public void setMarksObtained(Short marksObtained) {
        this.marksObtained = marksObtained;
    }
}
