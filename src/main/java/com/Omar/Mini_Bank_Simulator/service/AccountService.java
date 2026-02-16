package com.Omar.Mini_Bank_Simulator.service;

import com.Omar.Mini_Bank_Simulator.controller.AccountController;
import com.Omar.Mini_Bank_Simulator.exception.NotFoundException;
import com.Omar.Mini_Bank_Simulator.exception.UnauthorizedException;
import com.Omar.Mini_Bank_Simulator.model.Account;
import com.Omar.Mini_Bank_Simulator.model.User;
import com.Omar.Mini_Bank_Simulator.repo.AccountRepo;
import com.Omar.Mini_Bank_Simulator.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AccountService {
    @Autowired
    UserRepo userRepo;

    @Autowired
    AccountRepo accountRepo;

    @Autowired
    AuthService authService;

    public Account createAccount(User user) {

        if(user == null) {
            throw new UnauthorizedException("UnAuthorized");
        }

        String accountNumber = generateAccountNumber();

        Account account = new Account();
        account.setUser(user);
        account.setAccountNumber(accountNumber);
        account.setBalance(0);

        return accountRepo.save(account);

    }


    private String generateAccountNumber() {
        String accountNumber;

        do {
            accountNumber = "1000" + (int)(Math.random() * 900000); // Example: 1000456789
        } while (accountRepo.existsByAccountNumber(accountNumber));

        return accountNumber;
    }

    public List<Account> getAllAccounts() {
        User user = authService.getCurrentUser();
        if(user == null) {
            throw new UnauthorizedException("UnAuthorized");
        }
        List<Account> accounts = accountRepo.findByUser(user);

        return accounts;
    }


    public Account getAccount(String id) {
        User user = authService.getCurrentUser();
        if (user == null) {
            throw new UnauthorizedException("Unauthorized");
        }

        Account account = accountRepo.findByAccountNumber(id);
        if(account == null)
        {
            throw new NotFoundException("Account Not Found");
        }

        if(!account.getUser().getId().equals(user.getId())) {
            throw  new UnauthorizedException("This account does not belong to you");
        }

        return account;
    }
}
