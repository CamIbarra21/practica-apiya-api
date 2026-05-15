package com.pagoya.pagoyaapi.shared.exception;

public class DuplicateBillingException extends RuntimeException {
    public DuplicateBillingException() {
        super("Este tipo de pago ya se ha realizado");
    }
}
