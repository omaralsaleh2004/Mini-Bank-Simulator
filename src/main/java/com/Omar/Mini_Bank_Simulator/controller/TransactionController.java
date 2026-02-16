package com.Omar.Mini_Bank_Simulator.controller;

import com.Omar.Mini_Bank_Simulator.dto.*;
import com.Omar.Mini_Bank_Simulator.model.Transaction;
import com.Omar.Mini_Bank_Simulator.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/transaction")
public class TransactionController {

    @Autowired
    TransactionService transactionService;
    @Autowired
    TransactionMapper transactionMapper;

    @PostMapping("/deposit/{accountNumber}")
    public ResponseEntity<TransactionResponse> deposit(@PathVariable String accountNumber , @RequestBody DepositRequest depositRequest) {
        Transaction transaction = transactionService.deposit(accountNumber , depositRequest.getAmount());
        return ResponseEntity.ok().body(transactionMapper.toResponse(transaction));
    }

    @PostMapping("/withdraw/{accountNumber}")
    public ResponseEntity<TransactionResponse> withdraw(@PathVariable String accountNumber , @RequestBody WithdrawRequest withdrawRequest){

        Transaction transaction = transactionService.withdraw(accountNumber , withdrawRequest.getAmount());
        return ResponseEntity.ok().body(transactionMapper.toResponse(transaction));
    }

    @PostMapping("/transfer")
    public ResponseEntity<TransactionResponse> transfer(@RequestBody TransferRequest transferRequest){
        Transaction transaction = transactionService.transfer(transferRequest.accountNumber() , transferRequest.accountReceiver() , transferRequest.amount());
        return ResponseEntity.ok().body(transactionMapper.toResponse(transaction));
    }

}
