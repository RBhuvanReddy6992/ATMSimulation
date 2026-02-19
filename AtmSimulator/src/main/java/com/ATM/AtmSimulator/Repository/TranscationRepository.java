package com.ATM.AtmSimulator.Repository;

import com.ATM.AtmSimulator.Model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TranscationRepository extends JpaRepository<Transaction,Integer> {
}
