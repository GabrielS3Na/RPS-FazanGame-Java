Proiect "Fazan" si "Piatra-Hartie-Foarfeca"

Proiect care implementeaza jocul de Fazan, precedat de o etapa mica de RockPaperScissors pentru a determina cine incepe jocul de Fazan.

Caracteristici
    - Multithreading - implementarea mecanicilor de joc in timp real (numararea alfabetului in gand)
    - Maven - gestionarea procesului de build
    - Collections - pentru gestionarea listelor
    - utilizarea Java Streams pentru filtrarea raspunsulor calculatorului
    - Sisteme de exceptii

Instructiuni de joc

1. Etapa RPS (Rock Paper Scissors) pentru a stabili cine incepe jocul de Fazan
        -> jucatorul castiga -> return true -> computerul spune alfabetul iar jucatorul scrie "stop"
        -> computerul castiga -> return false -> jucatorul spune alfabetul iar computerul va afisa "stop", la un moment random, zicand alfabetul litera cu litera la interval de o secunda
2. Litera afisata este punctul de plecare al jocului de Fazan
3. Se introduce un cuvand care incepe cu litera respectiva
4. Se introduc cuvinte care incep cu ultimele 2 litere ale cuvantului precedent
5. Sunt acceptate doar cuvinte din dictionarul regasit in folderul "resources"
6. Pentru a renunta la runda in curs, jucatorul va introduce literele "ff"
7. Jocul se incheie cand jucatorul sau computerul ajung la literele "F-A-Z-A-N", atribuite in functie de fiecare runda
