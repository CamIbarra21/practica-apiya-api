package com.pagoya.pagoyaapi.shared.exception;

public class AccountNotOperativeException extends BusinessRuleException {
    public AccountNotOperativeException() {
        super("La cuenta de origen o destino no está oeprativa");
    }
}
