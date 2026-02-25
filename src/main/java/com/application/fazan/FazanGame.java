package com.application.fazan;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.stream.Collectors;

public class FazanGame {
    private final Scanner scanner;
    private final Random random = new Random();

    private boolean isComputerSayingAlphabet;
    private Set<String> dictionary = new HashSet<>();
    private final Set<String> usedWords = new HashSet<>();

    private int playerFazanIndex = 0;
    private int computerFazanIndex = 0;
    private final String FAZAN_CONST = "FAZAN";

    private volatile boolean stopFlag = false;
    private volatile char currentLetter = 'a';

    public FazanGame(boolean playerWonRPS, Scanner scanner) {
        this.isComputerSayingAlphabet = playerWonRPS;
        this.scanner = scanner;
        loadDictionary();
    }

    public void gameStart() {
        System.out.println("=== Incepe meciul===");

        while (playerFazanIndex < FAZAN_CONST.length() && computerFazanIndex < FAZAN_CONST.length()) {
            displayScores();
            playRound();
            usedWords.clear();
        }

        if (playerFazanIndex == FAZAN_CONST.length()) {
            System.out.println("Ai \"FAZAN\". Computerul a castigat");
        }else {
            System.out.println("Computerul are \"FAZAN\". FELICITARI, AI CASTIGAT!!!");
        }
    }

    private void playRound() {
        String startingLetter;
        boolean isPlayerTurn;

        if (isComputerSayingAlphabet) {
            startingLetter = computerLetter();
            isPlayerTurn = true;
        } else {
            startingLetter = playerLetter();
            isPlayerTurn = false;
        }

       boolean playerLostRound = runGameLoop(startingLetter, isPlayerTurn);

        if (playerLostRound) {
            playerFazanIndex++;
            isComputerSayingAlphabet = false;
        }else {
            computerFazanIndex++;
            isComputerSayingAlphabet = true;
        }
    }

    private boolean runGameLoop(String nextPrefix, boolean isPlayerTurn) {
        System.out.println("Runda incepe cu litera: " + nextPrefix.toUpperCase());

        while (true){
            if (isPlayerTurn) {
                if (!hasAvailableMoves(nextPrefix)){
                    System.out.println("Nu exista cuvinte care incep cu '" + nextPrefix + "'. Ai primit o litera");
                    return true;
                }
                String word = getPlayerInput(nextPrefix);
                if (word == null){
                    return true;
                }
                usedWords.add(word);
                nextPrefix = word.substring(word.length() - 2);
            } else {
                String word = getComputerResponse(nextPrefix);
                if (word == null){
                    System.out.println("M-ai inchis. Nu mai am cuvinte.");
                    return false;
                }
                System.out.println("Computerul zice: " + word.toUpperCase());
                usedWords.add(word);
                nextPrefix = word.substring(word.length() - 2);
            }
            isPlayerTurn = !isPlayerTurn;
        }
    }
    private String getPlayerInput(String prefix){
        while (true) {
            System.out.println("[" + prefix + "]: " );
            String input = scanner.nextLine().trim().toLowerCase();

            if (input.equals("ff")){
                return null;
            }
            if (isValid(input, prefix)){
                return input;
            }
            System.out.println("Cuvant invalid! (Asigura-te ca e in dictionare, are > 2 litere si nu e folosit in runda curenta");
        }
    }

    private String getComputerResponse(String prefix){
        List<String> options = dictionary.stream().filter(w -> isValid(w, prefix)).collect(Collectors.toList());

        if (options.isEmpty()){
            return null;
        }
        return options.get(random.nextInt(options.size()));
    }

    private boolean isValid(String word, String prefix){
        return word.length() > 2 &&
                word.startsWith(prefix) &&
                dictionary.contains(word) &&
                !usedWords.contains(word);
    }

    private boolean hasAvailableMoves(String prefix){
        return dictionary.stream().anyMatch(w -> w.startsWith(prefix) && !usedWords.contains(w) && w.length() > 2);
    }

    //Logica alfabet

    private String computerLetter() {
        System.out.print("Computerul va spune alfabetul. Scrie 'STOP' si voi afisa litera la care am ajuns: ");
        stopFlag = false;
        Thread thread = new Thread(() -> {
            char c = 'a';
            while(!stopFlag){
                currentLetter = c;
            try{
                Thread.sleep(1000);
            }catch (InterruptedException e){
                break;
            }
            if (c == 'z'){
                c='a';
                }else{
                c++;
            }
            }
        });
        thread.start();

        scanner.nextLine();
        stopFlag = true;
        try {
            thread.join();
            } catch (InterruptedException e){}

        System.out.println("Litera la care am ajuns este: " + Character.toUpperCase(currentLetter));
        return String.valueOf(currentLetter);
    }

    private String playerLetter(){
        System.out.println("Spune alfabetul in gand. Voi spune 'STOP cand voi considera eu.");
        try{
            Thread.sleep(2000 + random.nextInt(2000));
        }catch (InterruptedException e){}
        System.out.println("***");
        System.out.println("STOP");
        System.out.println("***");
        System.out.println("La ce litera ai ajuns?");
        String input = scanner.nextLine().trim().toLowerCase();
       if (input.isEmpty()){
           return "a";
       }else {
           return input.substring(0,1);
       }
    }

    private void displayScores(){
        System.out.println("__________________________");
        System.out.println("SCOR: JUCATOR [" + FAZAN_CONST.substring(0,playerFazanIndex) + "] - COMPUTER [" + FAZAN_CONST.substring(0,computerFazanIndex) + "]");
        System.out.println("__________________________");
    }

    private void loadDictionary(){
        try(InputStream is = getClass().getClassLoader().getResourceAsStream("Wordlist Romanian.txt")){
            if (is == null){
                System.out.println("Dictionarul nu a fost gasit in resources!");
                return;
            }
            try(BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8))){
                dictionary = bufferedReader.lines().map(String::trim).map(String::toLowerCase).filter(line -> line.length() > 2).collect(Collectors.toSet());
            }
        } catch (IOException e){
            System.out.println("Eroare la citirea dictionarului");
        }
    }
}
