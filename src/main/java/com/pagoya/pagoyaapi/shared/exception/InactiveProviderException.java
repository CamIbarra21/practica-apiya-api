package com.pagoya.pagoyaapi.shared.exception;

public class InactiveProviderException extends RuntimeException {
    public InactiveProviderException() {
        super("El servicio a pagar no está activo");
    }
}
