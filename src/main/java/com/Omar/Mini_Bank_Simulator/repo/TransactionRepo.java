package com.Omar.Mini_Bank_Simulator.repo;


import com.Omar.Mini_Bank_Simulator.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction , Integer> {

}
