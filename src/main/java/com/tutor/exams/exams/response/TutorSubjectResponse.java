package com.tutor.exams.exams.response;

import java.util.List;

public class TutorSubjectResponse {

    private Long tutorId;
    private String tutorName;
    private List<SubjectResponse> subjects;

    public Long getTutorId() {
        return tutorId;
    }
    public void setTutorId(Long tutorId) {
        this.tutorId = tutorId;
    }
    public String getTutorName() {
        return tutorName;
    }
    public void setTutorName(String tutorName) {
        this.tutorName = tutorName;
    }
    public List<SubjectResponse> getSubjects() {
        return subjects;
    }
    public void setSubjects(List<SubjectResponse> subjects) {
        this.subjects = subjects;
    }

}
