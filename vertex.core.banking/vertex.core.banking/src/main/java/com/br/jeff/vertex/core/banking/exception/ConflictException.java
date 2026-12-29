package com.br.jeff.vertex.core.banking.exception;
// If violated rules
public class ConflictException extends RuntimeException {
    public ConflictException(String message){
        super(message);
    }
}