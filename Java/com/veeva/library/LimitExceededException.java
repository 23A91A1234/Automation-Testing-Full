package com.veeva.library;

public class LimitExceededException extends Exception{
    public LimitExceededException(String message)
    {
        super(message);
    }
}
