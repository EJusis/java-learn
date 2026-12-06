package basics.syntax;
import java.util.Scanner;

public class BasicSyntaxExercises {
    static void main() {
//        printUserProfile();
        calculateRectangleArea();
    }

    static void calculateRectangleArea() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter rectangle length: ");
        double length = scanner.nextDouble();

        System.out.print("Enter rectangle width: ");
        double width = scanner.nextDouble();

        double rectangleArea = length * width;
        System.out.printf("Rectangle area is: %.2f%n", rectangleArea);

        scanner.close();
    }

    static void printUserProfile() {
        String firstName = "John";
        String lastName = "Smith";
        int age = 28;
        double height = 1.82;
        double weight = 78.5;
        boolean isStudent = false;
        char bloodType = 'A';
        long stepsThisYear = 3_500_000_000L;

        final int CURRENT_YEAR = 2026;
        String fullName = firstName + " " + lastName;
        double bmi = weight / (height * height);
        int ageInMonths = age * 12;
        long avgStepsPerDay = stepsThisYear / 365;
        int birthYear = CURRENT_YEAR - age;
        double avgStepsPerDayWithDecimal = stepsThisYear / 365.0;

        System.out.println("Name: " + fullName);
        System.out.printf("Age: %d (%d months)%n", age, ageInMonths);
        System.out.println("Blood type: " + bloodType);
        System.out.println("Born in " + birthYear);
        System.out.println("Height: " + height + " m");
        System.out.println("Weight: " + weight + " kg");
        System.out.printf("BMI: %.1f%n", bmi);
        System.out.println("Student: " + isStudent);
        System.out.printf("Steps/day: %d (exact: %.2f)%n", avgStepsPerDay, avgStepsPerDayWithDecimal);
    }


}


