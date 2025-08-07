package com.srvlearn.jp.quiz.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srvlearn.jp.quiz.dto.QuestionRequestDTO;
import com.srvlearn.jp.quiz.dto.QuestionResponseDTO;
import com.srvlearn.jp.quiz.mappers.QuestionMapper;
import com.srvlearn.jp.quiz.models.Question;
import com.srvlearn.jp.quiz.repository.QuestionRepository;

@Service
public class QuestionService {

    @Autowired
    private QuestionRepository questionRepository;
    //Method to get question by ID
    public QuestionResponseDTO getQuestionById(Long id) {

        Optional<Question> question = questionRepository.findById(id);
        if (question.isPresent()) {
            QuestionResponseDTO questionResponseDTO = QuestionMapper.toDTO(question.get());
            return questionResponseDTO;
        } else {
            throw new RuntimeException("Question not found with this id: " + id);
        }
    }
    //Method to get all questions
    public List<QuestionResponseDTO> getAllQuestions() {

        List<Question> questions = questionRepository.findAll();
        List<QuestionResponseDTO> questionResponseDTOs = new ArrayList<>();

        if (questions.isEmpty())

            return null;

        else {

            questions.forEach(question -> {
                QuestionResponseDTO questionResponseDTO = new QuestionResponseDTO();
                questionResponseDTO = QuestionMapper.toDTO(question);
                questionResponseDTOs.add(questionResponseDTO);
            });

            return questionResponseDTOs;

        }
    }
    //Method to create question
    public QuestionResponseDTO createQuestion(QuestionRequestDTO questionRequestDTO) {
        Question question = QuestionMapper.toModel(questionRequestDTO);

        Question questionCreated = questionRepository.save(question);
        QuestionResponseDTO questionResponseDTO = QuestionMapper.toDTO(questionCreated);
        return questionResponseDTO;

    }
    //Method to update question
    public QuestionResponseDTO updateQuestion(QuestionRequestDTO questionRequestDTO) {
        Question question = QuestionMapper.toModel(questionRequestDTO);

        QuestionResponseDTO questionResponseDTO = QuestionMapper.toDTO(questionRepository.save(question));

        return questionResponseDTO;

    }
    //To delete question
    public String deleteQuestion(Long questionId) {
    
        questionRepository.deleteById(questionId);

        return questionId+ " is deleted";
    }

}
