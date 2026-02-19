package com.ATM.AtmSimulator.Service;

import com.ATM.AtmSimulator.Model.Benificiary;
import com.ATM.AtmSimulator.Repository.BenificiaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BenificiaryService {

    @Autowired
    private BenificiaryRepository br;

    // Get all beneficiaries
    public List<Benificiary> findAll() {
        return br.findAll();
    }

    // Get by account number
    public Benificiary getByAccountNumber(Long accountNumber) {
        return br.findByAccountnumber(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account Number Not Found"));
    }

    // Create account
    public Benificiary createAccount(Benificiary benificiary) {
        return br.save(benificiary);
    }

    // Update beneficiary
    public Benificiary updateBenificiaryDetails(Benificiary benificiary, Long accountnumber) {

        if (!br.existsById(accountnumber)) {
            throw new RuntimeException("Account Number not found");
        }

        benificiary.setAccountnumber(accountnumber); // ensure correct ID
        return br.save(benificiary);
    }

    // Delete beneficiary (return the deleted entity for controller)
    public Benificiary deleteByAcc(Long accountNumber) {

        Benificiary existing = br.findById(accountNumber)
                .orElseThrow(() -> new RuntimeException("Account Number not found"));

        br.deleteById(accountNumber);
        return existing; // return deleted entity
    }
}
