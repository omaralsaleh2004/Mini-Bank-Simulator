package com.Omar.Mini_Bank_Simulator.service;


import com.Omar.Mini_Bank_Simulator.enums.TransactionType;
import com.Omar.Mini_Bank_Simulator.exception.InvalidDataException;
import com.Omar.Mini_Bank_Simulator.exception.NotFoundException;
import com.Omar.Mini_Bank_Simulator.exception.UnauthorizedException;
import com.Omar.Mini_Bank_Simulator.model.Account;
import com.Omar.Mini_Bank_Simulator.model.Transaction;
import com.Omar.Mini_Bank_Simulator.model.User;
import com.Omar.Mini_Bank_Simulator.repo.AccountRepo;
import com.Omar.Mini_Bank_Simulator.repo.TransactionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    TransactionRepo transactionRepo;
    @Autowired
    AuthService authService;
    @Autowired
    AccountRepo accountRepo;

    @Transactional
    public Transaction deposit(String accountNumber , double amount) {
        User user = authService.getCurrentUser();

        if(user == null) {
            throw new UnauthorizedException("UnAuthorized");
        }
        if (amount <= 0) {
            throw new InvalidDataException("Amount must be greater than 0");
        }

        Account account = accountRepo.findByAccountNumber(accountNumber);

        if(account == null) {
            throw new NotFoundException("Account Not found");
        }

        if(!account.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("UnAuthorized");
        }

        double newBalance = account.getBalance() + amount;

        account.setBalance(newBalance);

        accountRepo.save(account);

        Transaction transaction = new Transaction();
        transaction.setTransactionType(TransactionType.DEPOSIT);
        transaction.setAmount(amount);
        transaction.setAccount(account);
        transaction.setReceiverAccount(null);
        transaction.setBalanceAfterTransaction(account.getBalance());
        transaction.setTimestamp(Timestamp.valueOf(LocalDateTime.now()));

        return transactionRepo.save(transaction);

    }

    @Transactional
    public Transaction withdraw(String accountNumber, double amount) {
        User user = authService.getCurrentUser();

        if(user == null) {
            throw new UnauthorizedException("UnAuthorized");
        }
        if (amount <= 0) {
            throw new InvalidDataException("Amount must be greater than 0");
        }

        Account account = accountRepo.findByAccountNumber(accountNumber);

        if(account == null) {
            throw new NotFoundException("Account Not found");
        }

        if(!account.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("UnAuthorized");
        }
        if(account.getBalance() < amount) {
            throw new InvalidDataException("Insufficient balance");
        }
        double newBalance = account.getBalance() - amount;

        account.setBalance(newBalance);
        accountRepo.save(account);

        Transaction transaction = new Transaction();
        transaction.setTransactionType(TransactionType.WITHDRAW);
        transaction.setAmount(amount);
        transaction.setAccount(account);
        transaction.setReceiverAccount(null);
        transaction.setBalanceAfterTransaction(account.getBalance());
        transaction.setTimestamp(Timestamp.valueOf(LocalDateTime.now()));

        return transactionRepo.save(transaction);

    }

    @Transactional
    public Transaction transfer(String accountNumber, String accountReceiver, double amount) {
        User user = authService.getCurrentUser();

        if(user == null) {
            throw new UnauthorizedException("UnAuthorized");
        }
        if (amount <= 0) {
            throw new InvalidDataException("Amount must be greater than 0");
        }

        Account account = accountRepo.findByAccountNumber(accountNumber);
        Account receiverAccount = accountRepo.findByAccountNumber(accountReceiver);
        if(account == null || receiverAccount == null) {
            throw new NotFoundException("Account Not found");
        }

        if(!account.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedException("UnAuthorized");
        }

        if(account.getAccountNumber().equals(receiverAccount.getAccountNumber())) {
            throw new InvalidDataException("You can't transfer money to your own account");
        }

        if(account.getBalance() < amount) {
            throw new InvalidDataException("Insufficient balance");
        }
        account.setBalance(account.getBalance() - amount);
        receiverAccount.setBalance(receiverAccount.getBalance() + amount);

        accountRepo.save(account);
        accountRepo.save(receiverAccount);

        Transaction transaction = new Transaction();

        transaction.setTransactionType(TransactionType.TRANSFER);
        transaction.setAmount(amount);
        transaction.setAccount(account);
        transaction.setReceiverAccount(receiverAccount);
        transaction.setBalanceAfterTransaction(account.getBalance());
        transaction.setTimestamp(Timestamp.valueOf(LocalDateTime.now()));

        return transactionRepo.save(transaction);
    }
}
