package com.lms.repository;

import com.lms.model.Quiz;
import com.lms.model.QuizSubmission;
import com.lms.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuizSubmissionRepository extends JpaRepository<QuizSubmission, Long> {
    List<QuizSubmission> findByQuiz(Quiz quiz);
    List<QuizSubmission> findByStudent(User student);
}