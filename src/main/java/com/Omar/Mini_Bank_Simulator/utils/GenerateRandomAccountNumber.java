package com.Omar.Mini_Bank_Simulator.utils;

import com.Omar.Mini_Bank_Simulator.repo.AccountRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class GenerateRandomAccountNumber {

    @Autowired
    private AccountRepo accountRepo;

    public String generateAccountNumber() {
        String accountNumber;

        do {
            accountNumber = "1000" + (int)(Math.random() * 900000); // Example: 1000456789
        } while (accountRepo.existsByAccountNumber(accountNumber));

        return accountNumber;
    }
}
