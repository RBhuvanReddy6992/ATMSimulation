package com.ATM.AtmSimulator.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

import com.ATM.AtmSimulator.Model.Address;
import com.ATM.AtmSimulator.Repository.AddressRepository;

@Service
public class AddressService {

	@Autowired
	AddressRepository ar;

	public List<Address> findAll() {
		
		return ar.findAll();
	}

	public Address findByIfsccode(String ifsccode) {
	    return ar.findById(ifsccode)
	             .orElseThrow(() -> new RuntimeException("IFSC code not found"));
	}

}
