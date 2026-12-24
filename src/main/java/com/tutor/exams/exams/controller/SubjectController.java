package com.tutor.exams.exams.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tutor.exams.exams.request.TutorSubjectRequest;
import com.tutor.exams.exams.response.StatusResponse;
import com.tutor.exams.exams.response.SubjectResponse;
import com.tutor.exams.exams.service.TutorSubjectServiceImpl;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping(path = "/subjects")
public class SubjectController {

    @Autowired
    private TutorSubjectServiceImpl tutorSubjectServiceImpl;

    @GetMapping("/getTutorSubjects")
    public List<SubjectResponse> getTutorSubjects(@RequestParam(required = true) Long tutorId) {
        return tutorSubjectServiceImpl.getTutorSubjects(tutorId);
    }

    @PostMapping("/addTutorSubject")
    public StatusResponse addTutorSubject(@RequestBody TutorSubjectRequest tutorSubjectRequest) {
        return tutorSubjectServiceImpl.addTutorSubject(tutorSubjectRequest);
    }

}
