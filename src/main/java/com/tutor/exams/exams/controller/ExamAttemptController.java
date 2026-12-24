package com.tutor.exams.exams.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tutor.exams.exams.request.StudentAttemptRequest;
import com.tutor.exams.exams.response.StatusResponse;
import com.tutor.exams.exams.service.StudentAttemptServiceImpl;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping(path = "/examAttempts")
public class ExamAttemptController {

    @Autowired
    StudentAttemptServiceImpl studentAttemptServiceImpl;

    @PostMapping("/submitAttempt")
    public StatusResponse submitAttempt(@RequestBody StudentAttemptRequest studentAttemptRequest) {
        return studentAttemptServiceImpl.submitAttempt(studentAttemptRequest);
    }

}
