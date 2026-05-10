package com.pagoya.pagoyaapi.shared.exception;

public class CustomerProfileAlreadyExistsException extends BusinessRuleException{
    public CustomerProfileAlreadyExistsException() {
        super("El usuario ya tiene un perfil de cliente");
    }
}
