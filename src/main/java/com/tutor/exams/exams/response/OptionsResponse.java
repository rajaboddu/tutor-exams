package com.tutor.exams.exams.response;

public class OptionsResponse {
    private Long optionId;

    private String optionValue;

    private boolean ifAnswer;

    private char optionNo;

    public Long getOptionId() {
        return optionId;
    }

    public void setOptionId(Long optionId) {
        this.optionId = optionId;
    }

    public String getOptionValue() {
        return optionValue;
    }

    public void setOptionValue(String optionValue) {
        this.optionValue = optionValue;
    }

    public boolean isIfAnswer() {
        return ifAnswer;
    }

    public void setIfAnswer(boolean ifAnswer) {
        this.ifAnswer = ifAnswer;
    }

    public char getOptionNo() {
        return optionNo;
    }

    public void setOptionNo(char optionNo) {
        this.optionNo = optionNo;
    }

    
}
