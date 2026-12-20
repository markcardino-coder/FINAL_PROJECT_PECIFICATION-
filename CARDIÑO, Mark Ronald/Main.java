
import java.util.Scanner;
import linearapproximation.LinearApproximation;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
public class Main {
    
/**
 *
 * @author Asus
 */
     public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==========================================");
        System.out.println(" CARDINO: LINEAR APPROXIMATION");
        System.out.println(" DIFFERENTIAL ERROR ESTIMATOR");
        System.out.println("==========================================");

        System.out.println("This program uses f(x) = x^n");

        int n = readInt(input,
                "Enter exponent n (1-20): ");

        double a = readDouble(input,
                "Enter base point a (> 0): ");

        LinearApproximation model =
                new LinearApproximation(n, a);

        int choice;

        do {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Calculate approximation");
            System.out.println("2. Show simulation table");
            System.out.println("0. Exit");

            choice = readInt(input, "Choose: ");

            switch (choice) {

                case 1:

                    double x = readDouble(input,
                            "Enter x (> 0): ");

                    if (x <= 0) {

                        System.out.println(
                                "Error: x must be positive.");

                    } else {

                        System.out.printf(
                            "Exact f(x) = %.8f%n",
                            model.function(x));

                        System.out.printf(
                            "Derivative f'(a) = %.8f%n",
                            model.derivative(
                                    model.getBasePoint()));

                        System.out.printf(
                            "Linear approximation = %.8f%n",
                            model.linearApproximation(x));

                        System.out.printf(
                            "Differential df = %.8f%n",
                            model.differential(x));

                        System.out.printf(
                            "Absolute error = %.8f%n",
                            model.absoluteError(x));

                        System.out.printf(
                            "Percentage error = %.4f%%%n",
                            model.percentageError(x));
                    }

                    break;

                case 2:

                    double start = readDouble(input,
                            "Enter sweep start (> 0): ");

                    double end = readDouble(input,
                            "Enter sweep end: ");

                    int steps = readInt(input,
                            "Enter intervals (1-100): ");

                    model.printSweep(start, end, steps);

                    break;

                case 0:

                    System.out.println("Program ended.");
                    break;

                default:

                    System.out.println(
                            "Invalid menu choice.");
            }

        } while (choice != 0);

        input.close();
    }

    private static int readInt(
            Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (input.hasNextInt()) {
                return input.nextInt();
            }

            System.out.println(
                    "Please enter a whole number.");

            input.next();
        }
    }

    private static double readDouble(
            Scanner input, String prompt) {

        while (true) {

            System.out.print(prompt);

            if (input.hasNextDouble()) {
                return input.nextDouble();
            }

            System.out.println(
                    "Please enter a valid number.");

            input.next();
        }
    }
}