package com.ATM.AtmSimulator.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ATM.AtmSimulator.Model.Address;
import com.ATM.AtmSimulator.Service.AddressService;

@RestController
@RequestMapping("/api/address")
public class AddressController {
	
	@Autowired
	AddressService as;
	
	//GetMapping
    @GetMapping()
	public List<Address> getAlladdress(){
		return as.findAll();
	}
    
    //Get By AccountNumber
    @GetMapping("/ifsccode")
    public ResponseEntity<Address> getAddressByIfsc(@RequestParam String ifsccode) {
        Address add = as.findByIfsccode(ifsccode);
        return ResponseEntity.ok(add);
    }

    
    
    
}
