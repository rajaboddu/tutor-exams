package com.tutor.exams.exams.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tutor.exams.exams.request.ExamAddRequest;
import com.tutor.exams.exams.response.ExamResponse;
import com.tutor.exams.exams.response.StatusResponse;
import com.tutor.exams.exams.service.ExamsServiceImpl;



@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping(path = "/exams")
public class ExamsController {

    @Autowired
    ExamsServiceImpl examsServiceImpl;

    @PostMapping("/addExam")
    public StatusResponse addExams(@RequestBody ExamAddRequest examAddRequest) {
      return examsServiceImpl.addExams(examAddRequest);
    }

    @PutMapping("/updateExam")
    public StatusResponse updateExams(@RequestBody ExamAddRequest examAddRequest) {
      return examsServiceImpl.updateExams(examAddRequest);
    }
    
    @GetMapping("/getExams")
    public List<ExamResponse> getExams(@RequestParam(required = true) Long userId) {
        return examsServiceImpl.getExams(userId);
    }

    @GetMapping("/getExam/{examId}")
    public ExamResponse getExam(@PathVariable Long examId) {
        return examsServiceImpl.getExam(examId);
    }

}
