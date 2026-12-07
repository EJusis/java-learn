package basics.syntax;

import java.util.Scanner;

public class BasicSyntaxExercises {
    static final double TAX_RATE = 0.21;
    static final double MEMBER_DISCOUNT = 0.10;
    static final String LINE = "-".repeat(29);
    static final double FREE_SHIPPING_THRESHOLD = 50;
    static final double BULK_DISCOUNT = 0.05;

    static void main() {
//        printUserProfile();
//        calculateRectangleArea();
        checkout();
    }

    static void checkout() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter product name: ");
        String productName = scanner.nextLine();

        System.out.println("Enter price of the product: ");
        double productPrice = scanner.nextDouble();

        System.out.println("Enter quantity: ");
        int quantity = scanner.nextInt();

        if (quantity <= 0) {
            System.out.println("Error: quantity must be at least 1");
            return;
        }

        System.out.println("Are you a member? (true/false): ");
        boolean isMember = scanner.nextBoolean();

        double subtotal = calculateSubtotal(productPrice, quantity);

        double discount = calculateDiscount(subtotal, isMember);

        double afterDiscount = subtotal - discount;

        double tax = calculateTax(afterDiscount);

        double total = afterDiscount + tax;

        double amountToFreeShipping = calculateFreeShipping(total);

        System.out.println("=".repeat(10) + " RECEIPT " + "=".repeat(10));
        System.out.printf("%-14s%s%n", "Product:", productName);
        System.out.printf("%-14s%.2f x %d%n", "Price:", productPrice, quantity);
        System.out.printf("%-14s%.2f%n", "Subtotal:", subtotal);
        if (discount > 0) {
            System.out.printf("%-14s%.2f%n", "Discount:", -discount);
        }
        System.out.printf("%-14s%.2f%n", "Tax (21%):", tax);
        System.out.println(LINE);
        System.out.printf("%-14s%.2f%n", "TOTAL:", total);
        System.out.println("=".repeat(29));
        if (amountToFreeShipping == 0) {
            System.out.println("Free shipping is included!");
        } else {
            System.out.printf("Add %.2f more for free shipping%n", amountToFreeShipping);
        }
    }

    static double calculateSubtotal(double price, int quantity) {
        return price * quantity;
    }

    static double calculateDiscount(double subtotal, boolean isMember) {
        double discount;

        if (!isMember) {
            discount = subtotal > 100 ? subtotal * BULK_DISCOUNT : 0;
        } else {
            discount = subtotal * MEMBER_DISCOUNT;
        }

        return discount;
    }

    static double calculateTax(double amount) {
        return amount * TAX_RATE;
    }

    static double calculateFreeShipping(double total) {
        return total > FREE_SHIPPING_THRESHOLD ? 0 : FREE_SHIPPING_THRESHOLD - total;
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


