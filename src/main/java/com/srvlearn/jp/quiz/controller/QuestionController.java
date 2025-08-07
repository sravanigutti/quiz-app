package com.srvlearn.jp.quiz.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.function.LongPredicate;

import org.hibernate.sql.Update;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srvlearn.jp.quiz.Service.QuestionService;
import com.srvlearn.jp.quiz.dto.QuestionRequestDTO;
import com.srvlearn.jp.quiz.dto.QuestionResponseDTO;
import com.srvlearn.jp.quiz.models.Question;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    @GetMapping("/{questionId}")
    public QuestionResponseDTO getQuestionById(@PathVariable Long questionId) {
        QuestionResponseDTO questionResponseDTO = questionService.getQuestionById(questionId);
        return questionResponseDTO;
    }

    @GetMapping
    public List<QuestionResponseDTO> getAllQuestion() {

        List<QuestionResponseDTO> questionResponseDTOs = questionService.getAllQuestions();

        return questionResponseDTOs;

    }

    @PostMapping("/post-test")
    public QuestionResponseDTO createQuestion(@RequestBody QuestionRequestDTO questionRequestDTO) {
        QuestionResponseDTO questionResponseDTOpost = questionService.createQuestion(questionRequestDTO);
        return questionResponseDTOpost;
    }

    @PutMapping("/{questionId}")
    public QuestionResponseDTO updateQuestion(@PathVariable Long questionId, @RequestBody QuestionRequestDTO questionRequestDTO) {
        QuestionResponseDTO questionResponseDTOput = questionService.updateQuestion(questionRequestDTO);
        return questionResponseDTOput;

    }

    @DeleteMapping("/{questionId}")
    public String deleteQuestion(@PathVariable Long questionId) {
        String response = questionService.deleteQuestion(questionId);
        return response;
    }

}
