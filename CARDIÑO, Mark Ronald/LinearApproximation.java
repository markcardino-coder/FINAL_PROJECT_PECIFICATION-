/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package linearapproximation;

/**
 *
 * @author Asus
 */
public class LinearApproximation {

    /**
     * @param args the command line arguments
     */
   
/**
 * CARDINO - Linear Approximation
 * Model Class
 */
    private int exponent;
    private double basePoint;

    // Default constructor
    public LinearApproximation() {
        this(2, 1.0);
    }

    // Parameterized constructor
    public LinearApproximation(int exponent, double basePoint) {
        setExponent(exponent);
        setBasePoint(basePoint);
    }

    // Getters
    public int getExponent() {
        return exponent;
    }

    public double getBasePoint() {
        return basePoint;
    }

    // Setters with validation
    public void setExponent(int exponent) {
        if (exponent < 1 || exponent > 20) {
            System.out.println("Error: exponent must be 1 to 20. Using 2.");
            this.exponent = 2;
        } else {
            this.exponent = exponent;
        }
    }

    public void setBasePoint(double basePoint) {
        if (!Double.isFinite(basePoint) || basePoint <= 0) {
            System.out.println("Error: base point must be positive. Using 1.0.");
            this.basePoint = 1.0;
        } else {
            this.basePoint = basePoint;
        }
    }

    // Calculate f(x) = x^n
    public double function(double x) {
        return Math.pow(x, exponent);
    }

    // Calculate derivative f'(x)
    public double derivative(double x) {
        return exponent * Math.pow(x, exponent - 1);
    }

    // Calculate linear approximation
    public double linearApproximation(double x) {
        return function(basePoint)
                + derivative(basePoint) * (x - basePoint);
    }

    // Calculate differential
    public double differential(double x) {
        return derivative(basePoint) * (x - basePoint);
    }

    // Calculate absolute error
    public double absoluteError(double x) {
        return Math.abs(
                function(x) - linearApproximation(x)
        );
    }

    // Calculate percentage error
    public double percentageError(double x) {
        double exact = function(x);

        if (Math.abs(exact) < 1e-12) {
            return 0.0;
        }

        return absoluteError(x) / Math.abs(exact) * 100.0;
    }

    // Display simulation table
    public void printSweep(double start, double end, int steps) {

        if (!Double.isFinite(start)
                || !Double.isFinite(end)
                || start <= 0 || end <= 0
                || end < start
                || steps < 1 || steps > 100) {

            System.out.println("Invalid sweep range.");
            return;
        }

        System.out.println("\nLINEAR APPROXIMATION SWEEP");
        System.out.println("f(x) = x^" + exponent);
        System.out.println("a = " + basePoint);

        System.out.printf(
            "%-12s %-16s %-16s %-16s %-14s%n",
            "x", "Exact f(x)", "Approx. L(x)",
            "Abs. Error", "% Error"
        );

        for (int i = 0; i <= steps; i++) {

            double x = start + (end - start) * i / steps;

            System.out.printf(
                "%-12.5f %-16.6f %-16.6f %-16.6f %-14.4f%n",
                x,
                function(x),
                linearApproximation(x),
                absoluteError(x),
                percentageError(x)
            );
        }
    }
}
