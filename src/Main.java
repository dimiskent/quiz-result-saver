import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static final Scanner scanner = new Scanner(System.in);
    public static int points = 0;
    public static int questionAmount = 0;
    public static void main(String[] args) {
        // Ask for name
        String name;
        while (true) {
            System.out.print("Enter name: ");
            name = scanner.nextLine().trim();
            // Avoid empty names
            if(name.isEmpty()) System.out.println("Name can't be empty!");
            else break;
        }

        // Ask question
        askQuestion("What is 1+1?", 2, "0", "2", "3");
        askQuestion("What is the capital of France?", 3, "Brussels", "Berlin", "Paris", "Lille");
        askQuestion("How to say bread in French?", 1, "Pain", "Bread", "Psomi", "Baguette", "Chocolatine");
        askQuestion("What is 3*3?", 3, "3", "6", "9");
        askQuestion("Which language does Greece speak?", 1, "Greek", "French", "Romanian");

        // save name, score and question amount.
        try(BufferedWriter writer = new BufferedWriter(new FileWriter("results.txt", true))) {
            writer.append("Name: ").append(name);
            writer.newLine();
            writer.append("Score: ").append(String.valueOf(points)).append("/").append(String.valueOf(questionAmount));
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Cannot save file " + e.getMessage());
        }
    }
    public static void askQuestion(String question, int correctAnswer, String... answers) {
        System.out.println(question);
        for(int i = 0; i < answers.length; i++) {
            System.out.println(i+1 + ") " + answers[i]);
        }
        int answer;
        while (true) {
            System.out.print("=> ");
            if(scanner.hasNextInt()) {
                answer = scanner.nextInt();
                if(answer >= 1 && answer <= answers.length) break;
                else System.out.println("Choice must be between 1 and " + answers.length);
            } else {
                System.out.println("Must be a number!");
                scanner.nextLine();
            }
        }
        if(scanner.hasNextLine()) scanner.nextLine();
        questionAmount++;
        if(answer == correctAnswer) {
            System.out.println("Correct!");
            points++;
        } else System.out.println("Incorrect.");
    }
}
