package com.pagoya.pagoyaapi.shared.exception;

public class DniAlreadyExistsException extends BusinessRuleException{
    public DniAlreadyExistsException(String dni) {
        super("El DNI " + dni + " ya está registrado");
    }
}
