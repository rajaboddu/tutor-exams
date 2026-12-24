package com.tutor.exams.exams.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tutor.exams.exams.bo.Exams;
import com.tutor.exams.exams.bo.Option;
import com.tutor.exams.exams.bo.Questions;
import com.tutor.exams.exams.bo.StudentAttempt;
import com.tutor.exams.exams.bo.StudentMarks;
import com.tutor.exams.exams.bo.StudentQuestionsAttempt;
import com.tutor.exams.exams.repository.ExamRepository;
import com.tutor.exams.exams.repository.OptionsRepository;
import com.tutor.exams.exams.repository.QuestionRepository;
import com.tutor.exams.exams.repository.StudentAttemptRepository;
import com.tutor.exams.exams.repository.StudentMarksRepository;
import com.tutor.exams.exams.request.StudentAttemptRequest;
import com.tutor.exams.exams.response.StatusResponse;

@Service
public class StudentAttemptServiceImpl {

    @Autowired
    ExamRepository examRepository;

    @Autowired
    QuestionRepository questionRepository;

    @Autowired
    OptionsRepository optionsRepository;

    @Autowired
    StudentAttemptRepository studentAttemptRepository;

    @Autowired
    StudentMarksRepository studentMarksRepository;

    @Transactional
    public StatusResponse submitAttempt(StudentAttemptRequest studentAttemptRequest) {
        try {
            Exams exam = examRepository.findById(studentAttemptRequest.getExamId()).orElse(null);
            if (exam == null) {
                return new StatusResponse().withCode(404).withMessage("Exam not found.");
            }

            StudentAttempt studentAttempt = new StudentAttempt();
            studentAttempt.setExam(exam);
            studentAttempt.setStudentId(studentAttemptRequest.getStudentId());
            studentAttempt.setAttemptedOn(LocalDateTime.now());

            List<StudentQuestionsAttempt> studentQuestionsAttempts = new ArrayList<>();
            short marksObtained = 0;
            if (studentAttemptRequest.getAnswers() != null) {
                for (var answer : studentAttemptRequest.getAnswers()) {
                    Questions question = questionRepository.findById(answer.getQuestionId()).orElse(null);
                    Option option = optionsRepository.findById(answer.getOptionId()).orElse(null);
                    if (question == null || option == null) {
                        return new StatusResponse().withCode(400).withMessage("Invalid question or option.");
                    }
                    StudentQuestionsAttempt studentQuestionsAttempt = new StudentQuestionsAttempt();
                    studentQuestionsAttempt.setStudentAttempt(studentAttempt);
                    studentQuestionsAttempt.setQuestion(question);
                    studentQuestionsAttempt.setOption(option);
                    studentQuestionsAttempts.add(studentQuestionsAttempt);
                    if (Boolean.TRUE.equals(option.getIfAnswer()) && question.getTotalMarks() != null) {
                        marksObtained += question.getTotalMarks();
                    }
                }
            }
            studentAttempt.setStudentQuestionsAttempts(studentQuestionsAttempts);

            StudentAttempt savedAttempt = studentAttemptRepository.save(studentAttempt);

            StudentMarks studentMarks = new StudentMarks();
            studentMarks.setStudentAttempt(savedAttempt);
            studentMarks.setMarksObtained(marksObtained);
            studentMarksRepository.save(studentMarks);

            return new StatusResponse().withCode(200).withMessage("Attempt submitted successfully.");
        } catch (Exception e) {
            return new StatusResponse().withCode(500).withMessage("Error while submitting attempt.");
        }
    }

}
