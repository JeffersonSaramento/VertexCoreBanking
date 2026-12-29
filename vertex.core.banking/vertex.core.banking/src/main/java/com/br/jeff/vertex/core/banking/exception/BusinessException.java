package com.br.jeff.vertex.core.banking.exception;
// Invalid
public class BusinessException extends RuntimeException {
    public BusinessException(String message){
        super(message);
    }
}