package com.srvlearn.jp.quiz.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.srvlearn.jp.quiz.models.Candidates;

@Repository
public interface CandidateRepository extends JpaRepository<Candidates, Long>{

}
