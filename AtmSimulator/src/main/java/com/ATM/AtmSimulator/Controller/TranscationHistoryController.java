package com.ATM.AtmSimulator.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ATM.AtmSimulator.Model.TranscationHistory;
import com.ATM.AtmSimulator.Service.TranscationHistoryService;

@RestController
public class TranscationHistoryController {

    @Autowired
    private TranscationHistoryService ts;

    @GetMapping("/transactions")
    public ResponseEntity<List<TranscationHistory>> getAllTranscationHistory(
            @RequestParam Long accountnumber) {

        List<TranscationHistory> transactions =
                ts.findByAccountnumber(accountnumber);

        if (transactions.isEmpty()) {
            return ResponseEntity.noContent().build(); // 204
        }

        return ResponseEntity.ok(transactions); // 200
    }
}
