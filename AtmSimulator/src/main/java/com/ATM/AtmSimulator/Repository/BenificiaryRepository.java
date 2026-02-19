package com.ATM.AtmSimulator.Repository;

import com.ATM.AtmSimulator.Model.Benificiary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.lang.ScopedValue;
import java.util.Optional;

public interface BenificiaryRepository extends JpaRepository<Benificiary, Long> {


    Optional<Benificiary> findByAccountnumber(Long accountnumber);

   
}


