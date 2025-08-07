package com.srvlearn.jp.quiz.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.srvlearn.jp.quiz.dto.CandidateRequestDTO;
import com.srvlearn.jp.quiz.dto.CandidateResponseDTO;
import com.srvlearn.jp.quiz.models.Candidates;
import com.srvlearn.jp.quiz.Service.CandidateService;
import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

@Autowired
    private CandidateService candidateService;
// This method is used to get a candidate by ID    
    @GetMapping("/{candidateId}")
public CandidateResponseDTO getCandidateById(@PathVariable Long candidateId){
    CandidateResponseDTO candidateResponseDTO = candidateService.getCandidateById(candidateId);
    return candidateResponseDTO;
}

//This method is used to get all the candidates
@GetMapping
public List<CandidateResponseDTO> getAllCandidates(){ 

    List<CandidateResponseDTO> candidateResponseDTOs = candidateService.getAllCandidates();
    
    return candidateResponseDTOs;

}

// This method is used to update a candidate by ID
@PutMapping("/{candidateId}")

public CandidateResponseDTO updateCandidate(@PathVariable Long candidateId,@RequestBody CandidateRequestDTO candidateRequestDTO){
    
    CandidateResponseDTO candidateResponseDTOPut = candidateService.updateCandidate(candidateRequestDTO);
    
    return candidateResponseDTOPut;
}

// This method is used to create a new candidate
@PostMapping("/post-test")
    public CandidateResponseDTO createCandidate(@RequestBody  CandidateRequestDTO candidateRequestDTO){
            CandidateResponseDTO candidateResponseDTOPost = candidateService.createCandidate(candidateRequestDTO);
        return candidateResponseDTOPost;
    }

 // This method is used to delete a candidate by ID   
 @DeleteMapping("/{candidateId}")

    public String deleteCandidate(@PathVariable Long candidateId){

        String CandidateResponseDTODelete = candidateService.deleteCandidate(candidateId);
      
        return CandidateResponseDTODelete;
    }

}