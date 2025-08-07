package com.srvlearn.jp.quiz.mappers;

import com.srvlearn.jp.quiz.dto.CandidateRequestDTO;
import com.srvlearn.jp.quiz.dto.CandidateResponseDTO;
import com.srvlearn.jp.quiz.models.Candidates;

public class CandidateMapper {
    // This class is currently empty, but can be used for mapping CandidateRequestDTO to Candidate entity
    // and vice versa in the future.
    public static CandidateResponseDTO toDTO(Candidates candidate) {
        if (candidate == null) {
            return null;
        }
        CandidateResponseDTO dto = new CandidateResponseDTO();
        dto.setId(candidate.getId());
        dto.setFirstName(candidate.getFirstName());
        dto.setLastName(candidate.getLastName());
        dto.setGender(candidate.getGender());
        dto.setCity(candidate.getCity());
        dto.setPhoneNumber(candidate.getPhoneNumber());
        dto.setCandidateNumber(candidate.getCandidateNumber());
        return dto;
    }
    public static Candidates toModelel(CandidateRequestDTO candidateRequestDTO) {
        if (candidateRequestDTO == null) {
            return null;
        }
        Candidates Candidates = new Candidates();
        Candidates.setId(candidateRequestDTO.getId());
        Candidates.setFirstName(candidateRequestDTO.getFirstName());
        Candidates.setLastName(candidateRequestDTO.getLastName());
        Candidates.setGender(candidateRequestDTO.getGender());
        Candidates.setCity(candidateRequestDTO.getCity());
        Candidates.setPhoneNumber(candidateRequestDTO.getPhoneNumber());
        Candidates.setCandidateNumber(candidateRequestDTO.getCandidateNumber());
        return Candidates;
    }

}
