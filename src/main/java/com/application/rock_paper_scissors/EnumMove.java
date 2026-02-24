package com.application.rock_paper_scissors;

public enum EnumMove {

    PIATRA,
    FOARFECA,
    HARTIE;

    public static EnumMove fromString(String input) throws InvalidMoveException {
        if (input == null || input.isBlank()) {
            throw  new InvalidMoveException("Mutarea nu poate fi goala");
        }
        try {
            return EnumMove.valueOf(input.trim().toUpperCase());
        }catch (IllegalArgumentException e) {
            throw  new InvalidMoveException("Varianta invalida");
        }
    }
}
