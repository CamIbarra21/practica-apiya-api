package com.pagoya.pagoyaapi.shared.exception;

public class DuplicateAccountTypeException extends BusinessRuleException {
    public DuplicateAccountTypeException() {
        super("Ya existe una cuenta de este tipo");
    }
}
