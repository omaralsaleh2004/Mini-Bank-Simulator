package com.Omar.Mini_Bank_Simulator.dto;

import com.Omar.Mini_Bank_Simulator.enums.TransactionType;
import com.Omar.Mini_Bank_Simulator.model.Transaction;
import org.springframework.stereotype.Component;

import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {

    public TransactionResponse toResponse(Transaction transaction) {

        String accountNumber = null;
        String fromAccount = null;
        String toAccount = null;

        // Handle based on transaction type
        if (transaction.getTransactionType() == TransactionType.DEPOSIT ||
                transaction.getTransactionType() == TransactionType.WITHDRAW) {

            accountNumber = transaction.getAccount().getAccountNumber();

        } else if (transaction.getTransactionType() == TransactionType.TRANSFER) {

            fromAccount = transaction.getAccount().getAccountNumber();
            accountNumber = transaction.getAccount().getAccountNumber();
            if (transaction.getReceiverAccount() != null) {
                toAccount = transaction.getReceiverAccount().getAccountNumber();
            }
        }

        return new TransactionResponse(
                transaction.getId(),
                accountNumber,
                fromAccount,
                toAccount,
                transaction.getTransactionType(),
                transaction.getAmount(),
                transaction.getBalanceAfterTransaction(),
                transaction.getTimestamp()
        );
    }
}
