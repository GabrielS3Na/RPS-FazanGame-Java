package com.application;


import com.application.fazan.FazanGame;
import com.application.rock_paper_scissors.RockPaperScissors;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner=new Scanner(System.in);
        RockPaperScissors rps = new RockPaperScissors(scanner);
        boolean starter = rps.play();

        FazanGame fz = new FazanGame(starter, scanner);
        fz.gameStart();

    }
}
