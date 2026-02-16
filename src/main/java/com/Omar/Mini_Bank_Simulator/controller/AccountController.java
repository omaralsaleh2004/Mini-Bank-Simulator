package com.Omar.Mini_Bank_Simulator.controller;


import com.Omar.Mini_Bank_Simulator.dto.AccountMapper;
import com.Omar.Mini_Bank_Simulator.dto.AccountResponse;
import com.Omar.Mini_Bank_Simulator.exception.NotFoundException;
import com.Omar.Mini_Bank_Simulator.model.Account;
import com.Omar.Mini_Bank_Simulator.model.User;
import com.Omar.Mini_Bank_Simulator.service.AccountService;
import com.Omar.Mini_Bank_Simulator.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/account")
public class AccountController {

    @Autowired
    AccountService accountService;

    @Autowired
    AccountMapper accountMapper;

    @Autowired
    AuthService authService;

    @PostMapping("/create-account")
    public ResponseEntity<?> createAccount() {
        User user = authService.getCurrentUser();
        Account account = accountService.createAccount(user);
        if(account == null) {
            throw new NotFoundException("Something went wrong while creating account please try again");
        }
        return ResponseEntity.ok().body(Map.of("message", "Account Created Successfully"));
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> getAccount(@PathVariable String id){
        Account account = accountService.getAccount(id);

        return ResponseEntity.ok(
                accountMapper.toResponse(account)
        );
    }

    @GetMapping("/my-accounts")
    public ResponseEntity<?> getAllAccounts () {
        List<AccountResponse> accountList = accountService.getAllAccounts()
                .stream().map(account -> accountMapper.toResponse(account)).toList();

        return ResponseEntity.ok().body(accountList);
    }


}
