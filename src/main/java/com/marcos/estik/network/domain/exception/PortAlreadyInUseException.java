package com.marcos.estik.network.domain.exception;

public class PortAlreadyInUseException extends RuntimeException {

    public PortAlreadyInUseException(String message) {
        super(message);
    }
    
}
