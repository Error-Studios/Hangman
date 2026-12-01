// Holden Briggs
// The purpose of the code is to take in multiple strings of data from a file, choose one, read letters typed by a user, compare the letters to the letters of the chosen word, and keep track of previous letters correct, and previous guesses incorrect
// First the code finds a text file, fixes it for the code, and makes sure it works, it then prepares the scanners and random and the start screen, it then reads from an array to choose a word while preparing it to be able to loop when played again, next it takes in letters through the scanner and checks if they are in the word, not in the word, not valid, or already guessed and give points accordingly, then it decides weather you have won or lose according to if you've guessed all letters correct or have lost six lives through incorrect guesses, and gives you the ability to choose to play again ord quit, finally it creates the aski art and gives it the ability to change based on incorrect guesses.
 // Credits to Bro Code on YouTube for much of the code


import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        String filePath = "src/words.txt";
        ArrayList<String> words = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    words.add(line.trim().toLowerCase());
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find file");
        } catch (IOException e) {
            System.out.println("Something went wrong");
        }

        if (words.isEmpty()) {
            System.out.println("No words loaded, exiting");
            return;
        }

        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int wins = 0;
        int losses = 0;

        System.out.println("*******************");
        System.out.println("Welcome to Hangman!");
        System.out.println("*******************");

        boolean playAgain = true;
        while (playAgain) {
            String word = words.get(random.nextInt(words.size()));
            ArrayList<Character> wordState = new ArrayList<>();
            ArrayList<Character> guessedLetters = new ArrayList<>();
            int incorrectGuesses = 0;
            boolean gameOn = true;

            for (int i = 0; i < word.length(); i++) {
                wordState.add('_');
            }

            while (gameOn) {
                getHangmanArt(incorrectGuesses);

                System.out.print("Word: ");
                for (char c : wordState) {
                    System.out.print(c + " ");
                }
                System.out.println();

                System.out.print("Guess a letter: ");
                char guess = scanner.next().toLowerCase().charAt(0);

                if (guessedLetters.contains(guess)) {
                    System.out.println("You already guessed this letter.\n");
                    continue;
                }
                guessedLetters.add(guess);

                if (word.indexOf(guess) >= 0) {
                    System.out.println("Correct guess!\n");

                    for (int i = 0; i < word.length(); i++) {
                        if (word.charAt(i) == guess) {
                            wordState.set(i, guess);
                        }
                    }

                    if (!wordState.contains('_')) {
                        getHangmanArt(incorrectGuesses);
                        System.out.println("YOU WIN!");
                        System.out.println("The word was " + word);
                        wins++;
                        gameOn = false;
                    }
                } else {
                    incorrectGuesses++;
                    System.out.println("Wrong guess!\n");

                    if (incorrectGuesses >= 6) {
                        getHangmanArt(incorrectGuesses);
                        System.out.println("GAME OVER!");
                        System.out.println("The word was: " + word);
                        losses++;
                        gameOn = false;
                    }
                }
            }

            while (true) {
                System.out.println("Do you want to play again? (yes/no)");
                String answer = scanner.next().toLowerCase();
                if (answer.equals("yes")) {
                    break;
                } else if (answer.equals("no")) {
                    playAgain = false;
                    break;
                } else {
                    System.out.println("Not a valid response, try again.");
                }
            }
        }

        System.out.println("You have " + wins + " wins!");
        System.out.println("You have " + losses + " losses!");
        System.out.println("Thanks for playing!");
    }

    static void getHangmanArt(int incorrectGuesses) {

        if (incorrectGuesses == 0) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||       ");
            System.out.println("||       ");
            System.out.println("||       ");

        } else if (incorrectGuesses == 1) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||   0   ");
            System.out.println("||       ");
            System.out.println("||       ");

        } else if (incorrectGuesses == 2) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||   0   ");
            System.out.println("||   |   ");
            System.out.println("||       ");

        } else if (incorrectGuesses == 3) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||   0   ");
            System.out.println("|| / |   ");
            System.out.println("||       ");

        } else if (incorrectGuesses == 4) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||   0   ");
            System.out.println("|| / | \\");
            System.out.println("||       ");

        } else if (incorrectGuesses == 5) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||   0   ");
            System.out.println("|| / | \\");
            System.out.println("||  /    ");
        } else if (incorrectGuesses == 6) {
            System.out.println("---------");
            System.out.println("||   |   ");
            System.out.println("||   0   ");
            System.out.println("|| / | \\");
            System.out.println("||  / \\ ");
        }
    }
}