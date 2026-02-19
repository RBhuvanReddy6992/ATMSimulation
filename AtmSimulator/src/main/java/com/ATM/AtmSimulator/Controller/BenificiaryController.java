package com.ATM.AtmSimulator.Controller;

import com.ATM.AtmSimulator.Model.Benificiary;
import com.ATM.AtmSimulator.Service.BenificiaryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/benificiary")
public class BenificiaryController {

    @Autowired
    BenificiaryService bs;

    // Get all beneficiaries
    @GetMapping
    public List<Benificiary> getAllBenificiary() {
        return bs.findAll();
    }

    // Get by account number
    @GetMapping("/accNo")
    public ResponseEntity<Benificiary> getBenificiaryByAcc(@RequestParam Long accountnumber) {
        try {
            Benificiary acc = bs.getByAccountNumber(accountnumber);
            return ResponseEntity.ok(acc);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Create beneficiary
    @PostMapping("/create")
    public ResponseEntity<Benificiary> createBenificiaryAcc(@RequestBody Benificiary benificiary) {
        Benificiary user = bs.createAccount(benificiary);
        return ResponseEntity.ok(user);
    }

    // Update beneficiary
    @PutMapping("/update")
    public ResponseEntity<Benificiary> updateBenificiaryDetails(
            @RequestBody Benificiary benificiary,
            @RequestParam Long accountnumber
    ) {
        try {
            Benificiary user = bs.updateBenificiaryDetails(benificiary, accountnumber);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // Delete beneficiary
    @DeleteMapping("/delete")
    public ResponseEntity<Benificiary> deleteByAccNo(@RequestParam Long accountnumber) {
        try {
            Benificiary user = bs.deleteByAcc(accountnumber);
            return ResponseEntity.ok(user);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
