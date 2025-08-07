package com.srvlearn.jp.quiz.models;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "questions")
public class Question {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private String id;
    private String category;
    private String questionText;
    @Column(name = "option_1")
    private String optionOne;
    @Column(name = "option_2")
    private String optionTwo;
    @Column(name = "option_3")
    private String optionThree;
    private String difficultyLevel;
    private String answer;

    public String getId() {
        return id;
    }
    public void setId(String id){
        this.id = id;
    }

    public String getCategory(){
        return category;
    }

    public void setCategory(String category){
        this.category = category;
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
    public void setOptionTwo(String optionTwo)
    {
        this.optionTwo = optionTwo;
    }
    public String getOptionThree(){
        return optionThree;
    }
    public  void setOptionThree(String optionThree){
        this.optionThree = optionThree;
    }
    public String getDifficultyLevel(){
        return difficultyLevel;
    }
    public void setDifficultyLevel(String difficultyLevel){
        this.difficultyLevel = difficultyLevel;
    }
    public String getAnswer(){
        return answer;
    }
    public void setAnswer(String answer){
        this.answer = answer;   
    }

}
