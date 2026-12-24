package com.tutor.exams.exams.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.EntityGraph.EntityGraphType;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.tutor.exams.exams.bo.Exams;

@Repository
public interface ExamRepository extends CrudRepository<Exams, Long> {

    public List<Exams> findByCreatedBy(Long createdBy);

    @EntityGraph(type = EntityGraphType.LOAD, value = "exam.questions")
    public Exams findByExamId(Long examId);
}
