package com.srvlearn.jp.quiz.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.srvlearn.jp.quiz.dto.CandidateRequestDTO;
import com.srvlearn.jp.quiz.dto.CandidateResponseDTO;
import com.srvlearn.jp.quiz.mappers.CandidateMapper;
import com.srvlearn.jp.quiz.models.Candidates;
import com.srvlearn.jp.quiz.repository.CandidateRepository;

@Service
public class CandidateService {
    @Autowired
    CandidateRepository candidateRepository;
    public CandidateResponseDTO getCandidateById(Long id){

        Optional<Candidates> candidate = candidateRepository.findById(id);
        if(candidate.isPresent()){
            CandidateResponseDTO candidateResponseDTO = CandidateMapper.toDTO(candidate.get());
            return candidateResponseDTO;

        }
        else
            throw new RuntimeException("Candidate not found with this id: " + id);
      
    }
    //Method to get all candidates
    public List<CandidateResponseDTO> getAllCandidates(){

        List<Candidates> candidates =candidateRepository.findAll();
        List <CandidateResponseDTO> candidateResponseDTOs = new ArrayList<>();

        if(candidates.isEmpty())

        return null;
        
        else{
            candidates.forEach(candidate -> {
                CandidateResponseDTO candidateResponseDTO = new CandidateResponseDTO();
                candidateResponseDTO = CandidateMapper.toDTO(candidate);
                candidateResponseDTOs.add(candidateResponseDTO);
            });

            return candidateResponseDTOs;
        }

    }

    //Method to update candidate details
    public CandidateResponseDTO updateCandidate(CandidateRequestDTO candidateRequestDTO){
        Candidates candidates = CandidateMapper.toModelel(candidateRequestDTO);
        CandidateResponseDTO candidateResponseDTO = CandidateMapper.toDTO(candidateRepository.save(candidates));
        return candidateResponseDTO;

    }
    
    //Method to create candidate
    public CandidateResponseDTO createCandidate(CandidateRequestDTO candidateRequestDTO){
        Candidates candidates = CandidateMapper.toModelel(candidateRequestDTO);
        CandidateResponseDTO candidateResponseDTO = CandidateMapper.toDTO(candidateRepository.save(candidates));
        return candidateResponseDTO;

    }

    //Method to delete candidate
    public String deleteCandidate(Long candidateId){
        candidateRepository.deleteById(candidateId);
        return candidateId+ "is deleted";

}

}