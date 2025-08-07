package com.srvlearn.jp.quiz.dto;

public class QuestionResponseDTO {

private String id;
private String questionText;
private String optionOne;
private String optionTwo;
private String optionThree;
private String difficultyLevel;

public String getId(){
    return id;
}
public void setId(String id){
    this.id = id;
}
public String getQuestionText(){
    return questionText;
}
public void setQuestionText(String questionText){
   this.questionText = questionText;
}
public String getOptionOne(){
    return optionOne;
}
public void setOptionOne(String optionOne){
    this.optionOne = optionOne;
}

public String getOptionTwo(){
    return optionTwo;
}
public void setOptionTwo(String optionTwo){
    this.optionTwo = optionTwo;
}

public String getOptionThree(){
    return optionThree;
}
public void setOptionThree(String optionThree){
    this.optionThree = optionThree;
}

public String getdifficultyLevel(){
    return difficultyLevel;
}
public void setDifficultyLevel(String difficultyLevel)
{
    this.difficultyLevel = difficultyLevel;
}

}
