package com.luv2code.books.exceptions;

public class BooKNotFoundException extends  RuntimeException{
    public BooKNotFoundException(String message) {
        super(message);
    }

    public BooKNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public BooKNotFoundException(Throwable cause) {
        super(cause);
    }
}
