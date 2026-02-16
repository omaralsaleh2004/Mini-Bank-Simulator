package com.Omar.Mini_Bank_Simulator.dto;

import com.Omar.Mini_Bank_Simulator.model.Account;
import org.springframework.stereotype.Component;

@Component
public class AccountMapper {


    public AccountResponse toResponse(Account account) {
        return new AccountResponse(
                account.getAccountNumber(),
                account.getBalance()
        );
    }
}
