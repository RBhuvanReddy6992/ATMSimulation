package com.ATM.AtmSimulator.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.ATM.AtmSimulator.Model.Account;

public interface AccountRepository extends JpaRepository<Account,Long> {

	

	 @Query("SELECT a.balance FROM Account a WHERE a.accountNumber = :accountNumber")
	    Optional<Double> findBalanceByAccountNumber(Long accountNumber);

	
}
