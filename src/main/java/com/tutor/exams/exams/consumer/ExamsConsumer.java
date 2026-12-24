package com.tutor.exams.exams.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import com.tutor.exams.exams.service.TutorSubjectServiceImpl;

@Component
public class ExamsConsumer {

    @Value("${kafka.topic.name.tutor-subject:tutor-subject}")
    private String tutorSubjectTopic;

    @Value("${kafka.group.id.exams-group:exams-group}")
    private String examsGroupId;

    @Autowired
    private TutorSubjectServiceImpl tutorSubjectService;

    @KafkaListener(topics = "tutor-subject", groupId = "exam-consumer-group")
    public void consumeTutorSubjectMessage(String message) {
      //  tutorSubjectService.addTutorSubject(message);
    }
}
