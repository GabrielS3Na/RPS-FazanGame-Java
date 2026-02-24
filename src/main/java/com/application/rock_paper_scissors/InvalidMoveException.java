package com.application.rock_paper_scissors;

public class InvalidMoveException extends Exception  {
    public InvalidMoveException(String message) {
        super(message);
    }
}
