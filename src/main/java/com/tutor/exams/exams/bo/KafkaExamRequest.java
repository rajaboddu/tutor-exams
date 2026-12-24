package com.tutor.exams.exams.bo;

import com.tutor.exams.exams.enums.ExamRequestStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "QUESTIONS_REQUESTS")
public class KafkaExamRequest {

    @Id
    @Column(name = "QUESTIONS_REQUESTS_ID")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "REQUEST_UUID", columnDefinition = "CHAR(36)")
    private String uuid;

    @Column(name = "REQUEST", columnDefinition = "TEXT")
    private String request;

    @Column(name = "ERROR_MESSAGE", columnDefinition = "TEXT")
    private String errorMsg;

    @Enumerated(EnumType.STRING)
    @Column(name = "STATUS", columnDefinition = "ENUM('processing','success','completed','failed')")
    private ExamRequestStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUuid() {
        return uuid;
    }

    public void setUuid(String uuid) {
        this.uuid = uuid;
    }

    public String getRequest() {
        return request;
    }

    public void setRequest(String request) {
        this.request = request;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }

    public ExamRequestStatus getStatus() {
        return status;
    }

    public void setStatus(ExamRequestStatus status) {
        this.status = status;
    }

}
