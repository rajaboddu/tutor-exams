package com.tutor.exams.exams.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tutor.exams.exams.bo.Exams;
import com.tutor.exams.exams.bo.KafkaExamRequest;
import com.tutor.exams.exams.bo.Option;
import com.tutor.exams.exams.bo.Questions;
import com.tutor.exams.exams.bo.Subject;
import com.tutor.exams.exams.enums.ExamRequestStatus;
import com.tutor.exams.exams.repository.ExamAddRequestRepository;
import com.tutor.exams.exams.repository.ExamRepository;
import com.tutor.exams.exams.repository.SubjectRepository;
import com.tutor.exams.exams.request.ExamAddRequest;
import com.tutor.exams.exams.response.ExamResponse;
import com.tutor.exams.exams.response.OptionsResponse;
import com.tutor.exams.exams.response.QuestionsResponse;
import com.tutor.exams.exams.response.StatusResponse;

@Service
public class ExamsServiceImpl {

    private final KafkaTemplate<String, String> kafkaTemplate;

    public ExamsServiceImpl(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Autowired
    SubjectRepository subjectRepository;

    @Autowired
    ExamRepository examRepository;

    @Autowired
    ExamAddRequestRepository examAddRequestRepository;

    @Value("${exam.add-exam.topic}")
    private String addExamTopic;

    private final static ObjectMapper om = new ObjectMapper();

    @Transactional
    public StatusResponse addExams(ExamAddRequest examAddRequest) {
        try {
            if (examAddRequest.getQuestions() != null && examAddRequest.getQuestions().size() < 10) {
                addExamsQuestions(examAddRequest);
            } else {// call kafka
                UUID uuid = UUID.randomUUID();
                String examAddRequestUuid = uuid.toString();
                KafkaExamRequest kafkaExamAddRequest = new KafkaExamRequest();
                kafkaExamAddRequest.setRequest(om.writeValueAsString(examAddRequest));
                kafkaExamAddRequest.setUuid(examAddRequestUuid);
                kafkaExamAddRequest.setStatus(ExamRequestStatus.processing);
                examAddRequestRepository.save(kafkaExamAddRequest);
                kafkaTemplate.send(addExamTopic, examAddRequestUuid);
            }
            return new StatusResponse().withCode(200).withMessage("Successfully created.");
        } catch (Exception e) {
            return new StatusResponse().withCode(500).withMessage("Error while creating.");
        }
    }

    @Transactional
    public StatusResponse updateExams(ExamAddRequest examAddRequest){
        try {

            return new StatusResponse().withCode(200).withMessage("Updated successfully.");
        } catch (Exception e) {
            return new StatusResponse().withCode(500).withMessage("Error while updating.");
        }
    }

    @Transactional
    private void addExamsQuestions(ExamAddRequest examAddRequest) {
        try{
            Exams exam = new Exams();
            exam.setCreatedBy(1l);
            exam.setModifiedBy(1l);
            exam.setCreatedOn(new Date());
            exam.setExamName(examAddRequest.getExamName());
            exam.setExamTimer(examAddRequest.getExamTimer());
            exam.setTotalMarks(examAddRequest.getTotalMarks());
            Subject exmSubject = subjectRepository.findBySubjectId(examAddRequest.getSubjectId());
            exam.setSubject(exmSubject);
            if (examAddRequest.getQuestions() != null && examAddRequest.getQuestions().size() > 0) {
                List<Questions> exmQuestions = new ArrayList<>();
                examAddRequest.getQuestions().forEach(question -> {
                    Questions newQuestion = new Questions();
                    newQuestion.setQuestionName(question.getQuestionName());
                    newQuestion.setTotalMarks(question.getTotalMarks());
                    List<Option> options = new ArrayList<>();
                    question.getOptions().forEach(option -> {
                        Option newOption = new Option();
                        newOption.setIfAnswer(option.isIfAnswer());
                        newOption.setOptionNo(option.getOptionNo());
                        newOption.setOptionValue(option.getOptionValue());
                        newOption.setQuestion(newQuestion);
                        options.add(newOption);
                    });
                    newQuestion.setOptions(options);
                    newQuestion.setExam(exam);
                    exmQuestions.add(newQuestion);
                });
                exam.setQuestions(exmQuestions);
                examRepository.save(exam);
            }
        }catch(Exception e){
            String eM = e.getMessage();
        }
    }

    @Transactional(readOnly = true)
    public List<ExamResponse> getExams(Long userId) {
        List<ExamResponse> examResponse = new ArrayList<>();
        try {
            List<Exams> exams = examRepository.findByCreatedBy(userId);
            exams.forEach(exam -> {
                ExamResponse exmRes = new ExamResponse();
                exmRes.setCreatedBy(exam.getCreatedBy());
                exmRes.setCreatedOn(exam.getCreatedOn());
                exmRes.setExamId(exam.getExamId());
                exmRes.setExamName(exam.getExamName());
                exmRes.setExamTimer(exam.getExamTimer());
                exmRes.setTotalMarks(exam.getTotalMarks());
                examResponse.add(exmRes);
            });
        } catch (Exception e) {
            String em = e.getMessage();
        }
        return examResponse;
    }

    @Transactional(readOnly = true)
    public ExamResponse getExam(Long examId) {
        ExamResponse singleExamResponse = new ExamResponse();
        try{
            Exams exam = examRepository.findByExamId(examId);
            singleExamResponse.setCreatedBy(exam.getCreatedBy());
            singleExamResponse.setCreatedOn(exam.getCreatedOn());
            singleExamResponse.setExamId(exam.getExamId());
            singleExamResponse.setExamName(exam.getExamName());
            singleExamResponse.setExamTimer(exam.getExamTimer());
            singleExamResponse.setTotalMarks(exam.getTotalMarks());
            if(exam.getQuestions() != null && exam.getQuestions().size() > 0){
                List<QuestionsResponse> questionsResponse = new ArrayList<>();
                exam.getQuestions().forEach(question -> {
                    QuestionsResponse quesRes = new QuestionsResponse();
                    quesRes.setQuestionId(question.getQuestionId());
                    quesRes.setQuestionName(question.getQuestionName());
                    quesRes.setTotalMarks(question.getTotalMarks());
                    List<OptionsResponse> questionOptions = new ArrayList<>();
                    if(question.getOptions() != null && question.getOptions().size() > 0){
                        question.getOptions().forEach(option -> {
                            OptionsResponse op = new OptionsResponse();
                            op.setIfAnswer(option.getIfAnswer());
                            op.setOptionId(option.getOptionId());
                            op.setOptionNo(option.getOptionNo());
                            op.setOptionValue(option.getOptionValue());
                            questionOptions.add(op);
                        });
                    }
                    quesRes.setOptions(questionOptions);
                    questionsResponse.add(quesRes);
                });
                singleExamResponse.setQuestions(questionsResponse); 
            }
        }
        catch (Exception e) {
            String em = e.getMessage();
        }
        return singleExamResponse;
    }
}
