package com.pagoya.pagoyaapi.shared.exception;

public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException() {
        super("Se tiene saldo insuficiente");
    }
}
