package com.tutor.exams.exams.bo;

import java.util.Date;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedAttributeNode;
import jakarta.persistence.NamedEntityGraph;
import jakarta.persistence.NamedEntityGraphs;
import jakarta.persistence.NamedSubgraph;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "EXAMS")
@NamedEntityGraphs(@NamedEntityGraph(name="exam.questions", 
    attributeNodes = {@NamedAttributeNode(value = "questions", subgraph = "question.options")}, 
    subgraphs = {@NamedSubgraph(name="question.options", 
    attributeNodes = {@NamedAttributeNode(value = "options")})}))
public class Exams {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EXAM_ID")
    private Long examId;

    @Column(name = "EXAM_NAME", nullable = false, length = 100)
    private String examName;

    @Column(name = "CREATED_ON", nullable = false)
    private Date createdOn;

    @Column(name = "CREATED_BY", nullable = false)
    private Long createdBy;

    @Column(name = "MODIFIED_BY", nullable = false)
    private Long modifiedBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SUBJECT_ID", nullable = false)
    private Subject subject;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "exam")
    private List<Questions> questions;

    @Column(name = "TIMER")
    private Short examTimer;

    @Column(name = "TOTAL_MARKS", nullable = false)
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

    public Long getModifiedBy() {
        return modifiedBy;
    }

    public void setModifiedBy(Long modifiedBy) {
        this.modifiedBy = modifiedBy;
    }

    public List<Questions> getQuestions() {
        return questions;
    }

    public void setQuestions(List<Questions> questions) {
        this.questions = questions;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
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
