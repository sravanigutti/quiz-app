package com.srvlearn.jp.quiz.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class QuestionRequestDTO {
    private String id;
    private String category;
    private String questionText;
    private String optionOne;
    private String optionTwo;
    private String optionThree;
    private String difficultyLevel;
    private String answer;

}
