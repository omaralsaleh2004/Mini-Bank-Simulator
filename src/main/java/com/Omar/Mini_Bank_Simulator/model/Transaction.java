package com.Omar.Mini_Bank_Simulator.model;


import com.Omar.Mini_Bank_Simulator.enums.TransactionType;
import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;

@Entity
@Data
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer Id;
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    private double amount;
    @Column(nullable = false)
    private double balanceAfterTransaction;
    private Timestamp timestamp;
    @ManyToOne
    private Account account;
    @ManyToOne
    @JoinColumn(nullable = true)
    private Account receiverAccount;

}
