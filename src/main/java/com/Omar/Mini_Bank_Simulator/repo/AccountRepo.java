package com.Omar.Mini_Bank_Simulator.repo;

import com.Omar.Mini_Bank_Simulator.model.Account;
import com.Omar.Mini_Bank_Simulator.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AccountRepo extends JpaRepository<Account , Integer> {

   boolean existsByAccountNumber(String accountNumber);


    List<Account> findByUser(User user);

    Account findByAccountNumber(String id);
}
