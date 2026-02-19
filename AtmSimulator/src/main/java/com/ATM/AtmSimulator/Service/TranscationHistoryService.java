package com.ATM.AtmSimulator.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ATM.AtmSimulator.Model.TranscationHistory;
import com.ATM.AtmSimulator.Repository.TranscationHistoryRepository;

@Service
public class TranscationHistoryService {

    @Autowired
    private TranscationHistoryRepository tr;

    public List<TranscationHistory> findByAccountnumber(Long accountnumber) {
        return tr.findByAccount_AccountNumber(accountnumber);
    }
}
