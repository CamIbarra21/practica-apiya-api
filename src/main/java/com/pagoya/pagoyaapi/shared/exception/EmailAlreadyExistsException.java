package com.pagoya.pagoyaapi.shared.exception;

public class EmailAlreadyExistsException extends BusinessRuleException{
    public EmailAlreadyExistsException(String email) {
        super("El email " + email + " ya está registrado");
    }
}
