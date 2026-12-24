package com.tutor.exams.exams.bo;

import jakarta.persistence.*;

@Entity
@Table(
    name = "OPTIONS",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "Uk_QUESTIONID_OPTION_NO",
            columnNames = {"QUESTION_ID", "OPTION_NO"}
        )
    }
)
public class Option {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "OPTION_ID")
    private Long optionId;

    @Column(name = "OPTION_NO", nullable = false, length = 1)
    private char optionNo;   // A, B, C, D

    @Column(name = "OPTION_VALUE", nullable = false, length = 25)
    private String optionValue;

    @Column(name = "IF_ANSWER", nullable = false)
    private boolean ifAnswer = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "QUESTION_ID", nullable = false)
    private Questions question;


    public Long getOptionId() {
        return optionId;
    }

    public void setOptionId(Long optionId) {
        this.optionId = optionId;
    }

    public char getOptionNo() {
        return optionNo;
    }

    public void setOptionNo(char optionNo) {
        this.optionNo = optionNo;
    }

    public String getOptionValue() {
        return optionValue;
    }

    public void setOptionValue(String optionValue) {
        this.optionValue = optionValue;
    }

    public Boolean getIfAnswer() {
        return ifAnswer;
    }

    public void setIfAnswer(Boolean ifAnswer) {
        this.ifAnswer = ifAnswer;
    }

    public Questions getQuestion() {
        return question;
    }

    public void setQuestion(Questions question) {
        this.question = question;
    }
}
