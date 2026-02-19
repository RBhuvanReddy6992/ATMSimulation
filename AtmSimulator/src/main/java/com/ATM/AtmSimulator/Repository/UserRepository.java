package com.ATM.AtmSimulator.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ATM.AtmSimulator.Model.User;

public interface UserRepository extends JpaRepository<User,Integer>{

 User findByUsername(String username);

Optional<User> findById(Long id);

}
