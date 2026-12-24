package com.tutor.exams.exams.response;

import java.util.List;

public class QuestionsResponse {
    private Long questionId;

    private String questionName;

    private List<OptionsResponse> options;

    private Short totalMarks;

    public Long getQuestionId() {
        return questionId;
    }

    public void setQuestionId(Long questionId) {
        this.questionId = questionId;
    }

    public String getQuestionName() {
        return questionName;
    }

    public void setQuestionName(String questionName) {
        this.questionName = questionName;
    }

    public List<OptionsResponse> getOptions() {
        return options;
    }

    public void setOptions(List<OptionsResponse> options) {
        this.options = options;
    }

    public Short getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Short totalMarks) {
        this.totalMarks = totalMarks;
    }

}
