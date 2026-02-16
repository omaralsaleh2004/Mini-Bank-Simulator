package com.Omar.Mini_Bank_Simulator.dto;

public record TransferRequest(
        String accountNumber,
        String accountReceiver,
        double amount
) {
}
