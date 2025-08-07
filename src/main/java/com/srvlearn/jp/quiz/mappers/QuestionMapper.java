package com.srvlearn.jp.quiz.mappers;

import com.srvlearn.jp.quiz.dto.QuestionRequestDTO;
import com.srvlearn.jp.quiz.dto.QuestionResponseDTO;
import com.srvlearn.jp.quiz.models.Question;

public class QuestionMapper {
    // Map domain objects to DTOs and vice versa
    public static QuestionResponseDTO toDTO(Question question) {
        if (question == null) {
            return null;
        }
        QuestionResponseDTO dto = new QuestionResponseDTO();
        dto.setId(question.getId());
        dto.setQuestionText(question.getQuestionText());
        dto.setOptionOne(question.getOptionOne());
        dto.setOptionTwo(question.getOptionTwo());
        dto.setOptionThree(question.getOptionThree());
        dto.setDifficultyLevel(question.getDifficultyLevel());
        return dto;
    }

    public static Question toModel(QuestionRequestDTO questionRequestDTO){

        if(questionRequestDTO == null){
            return null;
        }   
        else{
            Question question = new Question();
            question.setId(questionRequestDTO.getId());
            question.setCategory(questionRequestDTO.getCategory());
            question.setQuestionText(questionRequestDTO.getQuestionText());
            question.setOptionOne(questionRequestDTO.getOptionOne());
            question.setOptionTwo(questionRequestDTO.getOptionTwo());
            question.setOptionThree(questionRequestDTO.getOptionThree());
            question.setDifficultyLevel(questionRequestDTO.getDifficultyLevel());
            question.setAnswer(questionRequestDTO.getAnswer());
            return question;
        }
        

    }
}
