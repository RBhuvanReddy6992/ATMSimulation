package com.ATM.AtmSimulator.Repository;

import java.util.Optional; 

import org.springframework.data.jpa.repository.JpaRepository;

import com.ATM.AtmSimulator.Model.Address;





public interface AddressRepository extends JpaRepository<Address, String> {
    
}


