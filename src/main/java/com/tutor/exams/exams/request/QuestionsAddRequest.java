package com.tutor.exams.exams.request;

import java.util.List;

public class QuestionsAddRequest {

    private Long questionId;

    private String questionName;

    private List<OptionAddRequest> options;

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

    public List<OptionAddRequest> getOptions() {
        return options;
    }

    public void setOptions(List<OptionAddRequest> options) {
        this.options = options;
    }

    public Short getTotalMarks() {
        return totalMarks;
    }

    public void setTotalMarks(Short totalMarks) {
        this.totalMarks = totalMarks;
    }

}
