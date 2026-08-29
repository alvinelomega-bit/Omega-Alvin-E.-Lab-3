/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package alvin_omega_lab3_java;

import java.util.Scanner;
import static java.lang.Math.*;
/**
 *
 * @author Asus
 */
public class TrigonometryLab{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
         Scanner input = new Scanner(System.in);

      // PROBLEM 1: TRIGONOMETRIC FUNCTION CALCULATOR

        System.out.print("Enter an angle in degrees: ");
        double angle = input.nextDouble();
        double radians = toRadians(angle);

        System.out.println("\nChoose a trigonometric function:");
        System.out.println("1. Sine");
        System.out.println("2. Cosine");
        System.out.println("3. Tangent");
        System.out.println("4. All Three");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();

        switch (choice) {
            case 1:
                System.out.printf("sin(%.2f°) = %.6f%n",
                        angle, sin(radians));
                break;

            case 2:
                System.out.printf("cos(%.2f°) = %.6f%n",
                        angle, cos(radians));
                break;

            case 3:
                double normalizedAngle = ((angle % 360) + 360) % 360;

                if ((normalizedAngle >= 89 && normalizedAngle <= 91) ||
                    (normalizedAngle >= 269 && normalizedAngle <= 271)) {

                    System.out.println("WARNING: The angle is close to an "
                            + "undefined value of tangent.");
                    System.out.println("Tangent is undefined at 90° and 270°.");
                } else {
                    System.out.printf("tan(%.2f°) = %.6f%n",
                            angle, tan(radians));
                }
                break;

            case 4:
                System.out.printf("sin(%.2f°) = %.6f%n",
                        angle, sin(radians));

                System.out.printf("cos(%.2f°) = %.6f%n",
                        angle, cos(radians));

                normalizedAngle = ((angle % 360) + 360) % 360;

                if ((normalizedAngle >= 89 && normalizedAngle <= 91) ||
                    (normalizedAngle >= 269 && normalizedAngle <= 271)) {

                    System.out.println("WARNING: Tangent is close to "
                            + "an undefined value.");
                    System.out.println("tan(90°) and tan(270°) are undefined.");
                } else {
                    System.out.printf("tan(%.2f°) = %.6f%n",
                            angle, tan(radians));
                }
                break;

            default:
                System.out.println("Invalid choice.");

        input.close();
   

        /*
         * CRITICAL THINKING ANSWERS - PROBLEM 1
         *
         * 1. Why do we need to convert angles from degrees to radians?
         * Java's Math.sin(), Math.cos(), and Math.tan() functions expect
         * angles in radians. Therefore, an angle entered in degrees must
         * be converted using Math.toRadians().
         *
         * 2. What makes tangent undefined at certain angles?
         * Tangent is defined as sin(theta) / cos(theta). When cos(theta)
         * equals zero, division by zero occurs. Therefore, tangent is
         * undefined at 90°, 270°, and other equivalent angles.
         *
         * 3. How could you modify this program to also calculate
         * reciprocal functions?
         * We can calculate:
         * cosecant = 1 / sin(theta)
         * secant   = 1 / cos(theta)
         * cotangent = 1 / tan(theta)
         *
         * We should also check for division by zero before calculating
         * reciprocal functions.
         */


       
        // PROBLEM 2: ANGLE QUADRANT DETECTOR
     
            // PROBLEM 2: ANGLE QUADRANT DETECTOR

        System.out.print("Enter an angle in degrees: ");
        double quadrantAngle = input.nextDouble();
        double normalized = ((quadrantAngle % 360) + 360) % 360;

        System.out.printf("Normalized angle: %.2f°%n", normalized);

        if (normalized == 0) {
            System.out.println("The angle is on the positive x-axis.");
            System.out.println("Sine: 0");
            System.out.println("Cosine: Positive");
            System.out.println("Tangent: 0");

        } else if (normalized == 90) {
            System.out.println("The angle is on the positive y-axis.");
            System.out.println("Sine: Positive");
            System.out.println("Cosine: 0");
            System.out.println("Tangent: Undefined");

        } else if (normalized == 180) {
            System.out.println("The angle is on the negative x-axis.");
            System.out.println("Sine: 0");
            System.out.println("Cosine: Negative");
            System.out.println("Tangent: 0");

        } else if (normalized == 270) {
            System.out.println("The angle is on the negative y-axis.");
            System.out.println("Sine: Negative");
            System.out.println("Cosine: 0");
            System.out.println("Tangent: Undefined");

        } else if (normalized > 0 && normalized < 90) {
            System.out.println("Quadrant I");
            System.out.println("Sine: Positive");
            System.out.println("Cosine: Positive");
            System.out.println("Tangent: Positive");

        } else if (normalized > 90 && normalized < 180) {
            System.out.println("Quadrant II");
            System.out.println("Sine: Positive");
            System.out.println("Cosine: Negative");
            System.out.println("Tangent: Negative");

        } else if (normalized > 180 && normalized < 270) {
            System.out.println("Quadrant III");
            System.out.println("Sine: Negative");
            System.out.println("Cosine: Negative");
            System.out.println("Tangent: Positive");

        } else {
            System.out.println("Quadrant IV");
            System.out.println("Sine: Negative");
            System.out.println("Cosine: Positive");
            System.out.println("Tangent: Negative");
}
                
        }


        /*
         * CRITICAL THINKING ANSWERS - PROBLEM 2
         *
         * 1. Why is it important to normalize angles before determining
         * their quadrant?
         * Angles can be greater than 360° or negative. Normalizing them
         * makes it easier to determine their position within one complete
         * rotation from 0° to less than 360°.
         *
         * 2. How does the sign of trigonometric functions change across
         * different quadrants?
         *
         * Quadrant I:   sin +, cos +, tan +
         * Quadrant II:  sin +, cos -, tan -
         * Quadrant III: sin -, cos -, tan +
         * Quadrant IV:  sin -, cos +, tan -
         *
         * 3. What special considerations are needed for angles exactly
         * on the axes?
         * At 0°, 180°, and 360°, sine is zero and tangent is zero.
         * At 90° and 270°, cosine is zero, making tangent undefined.
         */


        // PROBLEM 3: RIGHT TRIANGLE SOLVER
        
        // PROBLEM 3: RIGHT TRIANGLE SOLVER

            System.out.println("What values do you know?");
            System.out.println("1. Two sides");
            System.out.println("2. One side and one angle");
            System.out.print("Enter your choice: ");

            int triangleChoice = input.nextInt();

            double opposite = 0;
            double adjacent = 0;
            double hypotenuse = 0;
            double angleA = 0;
            double angleB = 0;

        if (triangleChoice == 1) {

            System.out.println("\nWhich two sides do you know?");
            System.out.println("1. Opposite and Adjacent");
            System.out.println("2. Opposite and Hypotenuse");
            System.out.println("3. Adjacent and Hypotenuse");
            System.out.print("Enter your choice: ");

            int sideChoice = input.nextInt();

            if (sideChoice == 1) {

                System.out.print("Enter opposite side: ");
                opposite = input.nextDouble();

                System.out.print("Enter adjacent side: ");
                adjacent = input.nextDouble();

                if (opposite <= 0 || adjacent <= 0) {
                    System.out.println("Error: Sides must be positive.");
                } else {
                    hypotenuse = sqrt(pow(opposite, 2) + pow(adjacent, 2));

                    angleA = toDegrees(atan(opposite / adjacent));
                    angleB = 90 - angleA;
                }

            } else if (sideChoice == 2) {

                System.out.print("Enter opposite side: ");
                opposite = input.nextDouble();

                System.out.print("Enter hypotenuse: ");
                hypotenuse = input.nextDouble();

                if (opposite <= 0 || hypotenuse <= 0 ||
                    opposite >= hypotenuse) {

                    System.out.println("Error: The hypotenuse must be "
                            + "greater than the opposite side.");

                } else {
                    adjacent = sqrt(pow(hypotenuse, 2)
                            - pow(opposite, 2));

                    angleA = toDegrees(asin(opposite / hypotenuse));
                    angleB = 90 - angleA;
                }

            } else if (sideChoice == 3) {

                System.out.print("Enter adjacent side: ");
                adjacent = input.nextDouble();

                System.out.print("Enter hypotenuse: ");
                hypotenuse = input.nextDouble();

                if (adjacent <= 0 || hypotenuse <= 0 ||
                    adjacent >= hypotenuse) {

                    System.out.println("Error: The hypotenuse must be "
                            + "greater than the adjacent side.");

                } else {
                    opposite = sqrt(pow(hypotenuse, 2)
                            - pow(adjacent, 2));

                    angleA = toDegrees(acos(adjacent / hypotenuse));
                    angleB = 90 - angleA;
                }

            } else {
                System.out.println("Invalid choice.");
                
                if (opposite > 0 && adjacent > 0 && hypotenuse > 0 &&
            angleA > 0 && angleB > 0) {

            double area = 0.5 * opposite * adjacent;

            System.out.println("\n--- RIGHT TRIANGLE RESULTS ---");
            System.out.printf("Opposite side: %.4f%n", opposite);
            System.out.printf("Adjacent side: %.4f%n", adjacent);
            System.out.printf("Hypotenuse: %.4f%n", hypotenuse);
            System.out.printf("Angle A: %.4f°%n", angleA);
            System.out.printf("Angle B: %.4f°%n", angleB);
            System.out.println("Angle C: 90.0000°");
            System.out.printf("Area: %.4f%n", area);
    }

        }

        /*
         * CRITICAL THINKING ANSWERS - PROBLEM 3
         *
         * 1. Why must we validate that angles in a right triangle are
         * less than 90°?
         * A right triangle already has one angle equal to 90°. The other
         * two angles must therefore be greater than 0° and less than 90°.
         *
         * 2. How does your program handle the different cases of known
         * values?
         * The program uses switch-like conditional choices to determine
         * which sides or angle are known. It then selects the appropriate
         * Pythagorean theorem or trigonometric formula.
         *
         * 3. What would happen if a user entered values that don't form
         * a valid right triangle?
         * Invalid values could produce impossible calculations such as
         * the square root of a negative number or an invalid inverse
         * trigonometric value. Therefore, the program validates positive
         * sides and ensures that the hypotenuse is the longest side.
         */


        // PROBLEM 4: TRIGONOMETRIC IDENTITY VERIFIER
       
        System.out.print("Enter an angle in degrees: ");
        double identityAngle = input.nextDouble();
        double theta = toRadians(identityAngle);
        double sinValue = sin(theta);
        double cosValue = cos(theta);
        double tanValue = tan(theta);
        double tolerance = 1e-9;
        double left1 = pow(sinValue, 2) + pow(cosValue, 2);
        double right1 = 1;
        double difference1 = abs(left1 - right1);
        System.out.println("\nIdentity 1:");
        System.out.println("sin²θ + cos²θ = 1");
        System.out.printf("Left side:  %.10f%n", left1);
        System.out.printf("Right side: %.10f%n", right1);
        if (difference1 <= tolerance) {
            System.out.println("Result: TRUE - Identity holds.");
        } else {
            System.out.printf("Result: FALSE - Difference = %.10f%n",
                    difference1);
        }
        System.out.println("\nIdentity 2:");
        System.out.println("1 + tan²θ = sec²θ");
        if (abs(cosValue) < tolerance) {
            System.out.println("Result: UNDEFINED at this angle.");
            System.out.println("Cosine is zero, so tangent and secant "
                    + "are undefined.");
        } else {
            double secValue = 1 / cosValue;
            double left2 = 1 + pow(tanValue, 2);
            double right2 = pow(secValue, 2);
            double difference2 = abs(left2 - right2);
            System.out.printf("Left side:  %.10f%n", left2);
            System.out.printf("Right side: %.10f%n", right2);
            if (difference2 <= tolerance) {
                System.out.println("Result: TRUE - Identity holds.");
            } else {
                System.out.printf("Result: FALSE - Difference = %.10f%n",
                        difference2);
            }
        }
        double left3 = sin(2 * theta);
        double right3 = 2 * sinValue * cosValue;
        double difference3 = abs(left3 - right3);

        System.out.println("\nIdentity 3:");
        System.out.println("sin(2θ) = 2sinθcosθ");
        System.out.printf("Left side:  %.10f%n", left3);
        System.out.printf("Right side: %.10f%n", right3);

        if (difference3 <= tolerance) {
            System.out.println("Result: TRUE - Identity holds.");
        } else {
            System.out.printf("Result: FALSE - Difference = %.10f%n",
                    difference3);

        /*
         * CRITICAL THINKING ANSWERS - PROBLEM 4
         *
         * 1. Why do we need a tolerance when comparing floating-point
         * values?
         * Computers store floating-point numbers with limited precision.
         * Mathematical calculations can therefore produce very small
         * rounding errors. A tolerance allows us to consider two values
         * equal when their difference is sufficiently small.
         *
         * 2. Which identity might be most susceptible to floating-point
         * precision issues and why?
         * The identity 1 + tan²(theta) = sec²(theta) can be especially
         * sensitive near 90° and 270° because cosine approaches zero.
         * Tangent and secant can become extremely large, increasing
         * floating-point errors.
         *
         * 3. How could you extend this program to verify more complex
         * identities?
         * Additional identities can be added by calculating the left and
         * right sides separately, finding their absolute difference, and
         * comparing that difference with the tolerance.
         */
     
        
        //HUMANA ANG NA GYD ANG DAWG CHOI///
         
        }
        }
    }
}
