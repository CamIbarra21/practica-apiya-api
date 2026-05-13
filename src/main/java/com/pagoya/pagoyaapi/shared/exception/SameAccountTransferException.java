package com.pagoya.pagoyaapi.shared.exception;

public class SameAccountTransferException extends RuntimeException {
    public SameAccountTransferException() {
        super("La cuenta de origen y de transferencia no pueden ser las mismas.");
    }
}
