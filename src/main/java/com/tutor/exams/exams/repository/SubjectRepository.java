package com.tutor.exams.exams.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tutor.exams.exams.bo.Subject;

@Repository
public interface SubjectRepository extends CrudRepository<Subject, Long>{

    public Subject findBySubjectId(Long subjectId);
}
