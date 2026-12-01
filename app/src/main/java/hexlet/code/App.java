package hexlet.code;

import hexlet.code.games.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Please enter the game number and press Enter.");
        System.out.println("1 - Greet");
        System.out.println("2 - Even");
        System.out.println("3 - Calc");
        System.out.println("4 - GCD");
        System.out.println("5 - Progression");
        System.out.println("6 - Prime");
        System.out.println("0 - Exit");
        System.out.print("Your choice: ");

        int choice = scanner.nextInt();
        scanner.nextLine();
        System.out.println();

        switch (choice) {
            case 1:
                Cli.greetUserName();
                break;
            case 2:
                new EvenGame().play();
                break;
            case 3:
                new CalcGame().play();
                break;
            case 4:
                new GcdGame().play();
                break;
            case 5:
                new ProgressionGame().play();
                break;
            case 6:
                new PrimeGame().play();
                break;
            case 0:
                break;
            default:
                System.out.println("Invalid choice!");
                break;
        }
    }
}
