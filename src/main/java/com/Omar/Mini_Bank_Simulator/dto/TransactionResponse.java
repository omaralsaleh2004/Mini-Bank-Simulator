package com.Omar.Mini_Bank_Simulator.dto;

import com.Omar.Mini_Bank_Simulator.enums.TransactionType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Timestamp;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionResponse {
    Integer transactionId;
    String accountNumber;
    String fromAccount;
    String toAccount;
    TransactionType type;
    double amount;
    double balanceAfterTransaction;
    Timestamp time;
}


