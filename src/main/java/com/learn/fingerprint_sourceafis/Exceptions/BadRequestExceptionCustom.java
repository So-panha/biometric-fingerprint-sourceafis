package com.learn.fingerprint_sourceafis.Exceptions;

public class BadRequestExceptionCustom extends RuntimeException{

    public BadRequestExceptionCustom(String message){
        super(message);
    }

}
