package com.application.rock_paper_scissors;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    private final Scanner scanner;
    private final Random random = new Random();

    public RockPaperScissors(Scanner scanner) {
        this.scanner = scanner;
    }

    public boolean play() {
        while (true) {
            System.out.print("Ce varianta alegeti? (piatra/hartie/foarfeca) ");
            String input = scanner.nextLine();

            try {
                EnumMove playerMove = EnumMove.fromString(input);
                EnumMove computerMove = getRandomMove();

                if (playerMove == computerMove) {
                    System.out.println("Remiza. Mai jucam odata.");
                    continue;
                }

                if (playerWins(playerMove, computerMove)) {
                    System.out.println("Alegerea computerului " + computerMove + ".");
                    System.out.println("Ai castigat");
                    return true;
                }

                System.out.println("Alegerea computerului: " + computerMove);
                System.out.println("Computerul castiga.");
                return false;
            }catch(InvalidMoveException e) {
                System.out.println(e.getMessage() + ". Reincearca");
            }
        }
    }

    private EnumMove getRandomMove(){
        EnumMove[] moves = EnumMove.values();
        return moves[random.nextInt(moves.length)];
    }

    private boolean playerWins(EnumMove player, EnumMove computer){
        return (player == EnumMove.PIATRA && computer == EnumMove.FOARFECA) ||
                (player == EnumMove.HARTIE && computer == EnumMove.PIATRA) ||
                (player == EnumMove.FOARFECA && computer == EnumMove.HARTIE);
    }
}

