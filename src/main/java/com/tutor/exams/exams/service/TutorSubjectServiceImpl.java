package com.tutor.exams.exams.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.tutor.exams.exams.bo.TutorSubject;
import com.tutor.exams.exams.repository.TutorSubjectRepository;
import com.tutor.exams.exams.repository.impl.TutorSubjectRepositoryImpl;
import com.tutor.exams.exams.request.TutorSubjectRequest;
import com.tutor.exams.exams.response.StatusResponse;
import com.tutor.exams.exams.response.SubjectResponse;

@Service
public class TutorSubjectServiceImpl {

    @Autowired
    private TutorSubjectRepositoryImpl tutorSubjectRepositoryImpl;

    @Autowired
    private TutorSubjectRepository tutorSubjectRepository;

    private final static ObjectMapper objectMapper = new ObjectMapper();

   @Transactional(readOnly = true)
   public List<SubjectResponse> getTutorSubjects(Long tutorId){
      return tutorSubjectRepositoryImpl.getTutorSubjects(tutorId);
   }

   @Transactional
   public StatusResponse addTutorSubject(TutorSubjectRequest tutorSubjectRequest){
         try {
            List<TutorSubject> tutorSubjects = new ArrayList<>();
            for (Long subjectId : tutorSubjectRequest.getSubjectIds()) {
               TutorSubject tutorSubject = new TutorSubject();
               tutorSubject.setTutorId(tutorSubjectRequest.getTutorId());
               tutorSubject.setSubjectId(subjectId);
               tutorSubjects.add(tutorSubject);
            }
            tutorSubjectRepository.saveAll(tutorSubjects);
            return new StatusResponse().withCode(200).withMessage("Successfully added.");
         } catch (Exception e) {
            e.printStackTrace();
            return new StatusResponse().withCode(500).withMessage("Failed to add tutor subject.");
         }
   }
    
}
