package com.tutor.exams.exams.repository.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.tutor.exams.exams.response.SubjectResponse;

@Repository
public class TutorSubjectRepositoryImpl{
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<SubjectResponse> getTutorSubjects(Long tutorId){
        StringBuilder query = new StringBuilder("SELECT S.SUBJECT_ID AS subjectId, " +
        " S.SUBJECT_NAME AS subjectName " +
         " FROM TUTOR_SUBJECT TS " +
         " JOIN  SUBJECT S ON TS.SUBJECT_ID = S.SUBJECT_ID " +
         " WHERE TS.TUTOR_ID = " + tutorId);

        return jdbcTemplate.query(query.toString(), new BeanPropertyRowMapper(SubjectResponse.class));
    }
}
