package com.Omar.Mini_Bank_Simulator.exception;

public record ErrorResponse(
        int status,
        String error,
        String message
) {
}
