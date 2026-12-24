package com.tutor.exams.exams.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tutor.exams.exams.bo.Questions;

@Repository
public interface QuestionRepository extends CrudRepository<Questions, Long>{

}
