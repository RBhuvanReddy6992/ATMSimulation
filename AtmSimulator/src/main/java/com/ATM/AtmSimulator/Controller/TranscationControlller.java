package com.ATM.AtmSimulator.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ATM.AtmSimulator.Model.TranscationHistory;
import com.ATM.AtmSimulator.Service.TranscationService;

@RestController
public class TranscationControlller {
	@Autowired
	TranscationService ts;
	//Withdrawing amount
	@PostMapping("/withdraw")
	public ResponseEntity<String> Withdraw(@RequestParam Long accountnumber,@RequestParam Double amount){
		ts.withDraw(accountnumber,amount);
		return ResponseEntity.ok("Withdraw Successfull");
	}
	
	//DepositeAmount
	@PostMapping("/deposit")
    public ResponseEntity<String> deposit(
            @RequestParam Long accountNumber,
            @RequestParam Double amount) {

        ts.deposit(accountNumber, amount);
        return ResponseEntity.ok("Deposit successful");
    }
	
	//TransferAmount
	@PostMapping("/transfer")
    public ResponseEntity<String> transfer(
            @RequestParam Long fromAccount,
            @RequestParam Long toAccount,
            @RequestParam Double amount) {

        ts.transfer(fromAccount, toAccount, amount);
        return ResponseEntity.ok("Transfer successful");
    }
	
	//Transfer History
	@GetMapping("/history")
    public ResponseEntity<List<TranscationHistory>> history(
            @RequestParam Long accountNumber) {

        List<TranscationHistory> list =
                ts.getHistory(accountNumber);

        if (list.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(list);
    }
}
