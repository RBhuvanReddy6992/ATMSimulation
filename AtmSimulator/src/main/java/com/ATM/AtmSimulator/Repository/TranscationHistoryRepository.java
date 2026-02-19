package com.ATM.AtmSimulator.Repository;

import com.ATM.AtmSimulator.Model.TranscationHistory;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TranscationHistoryRepository
        extends JpaRepository<TranscationHistory, Integer> {

    List<TranscationHistory> findByAccount_AccountNumber(Long accountNumber);
}
