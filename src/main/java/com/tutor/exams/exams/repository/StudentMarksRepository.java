package com.tutor.exams.exams.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tutor.exams.exams.bo.StudentMarks;

@Repository
public interface StudentMarksRepository extends CrudRepository<StudentMarks, Long> {

}
