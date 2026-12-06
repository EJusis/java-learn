package basics.syntax;
import java.util.Scanner;

public class BasicSyntax {
    static void main(String[] args) {
//        variables();
        userInput();
    }

    static void variables() {
//     variables = a reusable container for a value
//                a variable behaves as if it was the value it contains


// Primitive = simple value stored directly in memory(stack) eg-I gave you 10rs.
// Reference = memory address (stack) that points to the (heap) eg-I owe you 10rs. the 10rs are in the bank


// primitive vs Reference
// ---------    ---------
// int           String
// double        array
// char          object
// boolean


// 2 steps to creating a variable
// -------------------------------
// 1.decleration e.g. -> int year;
// 2.assignment e.g. -> int year = 2027;

        // integers are for whole numbers only
        int age = 30;
        int year = 2026;
//        System.out.println("The year is " + year);


        // doubles are for numbers with a remainder
        double pi = 3.14;
        double price = 19.99;
        double temperature = -12.5;
//        System.out.println(pi);


        // chars are for single characters - NOTE: wrap value in single quotes
        char grade = 'A';
        char symbol = '!';
        char currency = '$';
//        System.out.println(currency);


        // booleans are for true/false values - NOTE: camelCase
        boolean isStudent = true;
        boolean isInStock = false;
        boolean isOnline = true;
//        System.out.println(isInStock);


        // strings are for series of characters - NOTE: wrap value in double quotes and type starts with an uppercase
        String name = "John Doe";
        String food = "Tuna";
    }

    static void userInput() {
// We use Scanner object from utilities to read user input
// NOTE: if you read integer/double first and then want to read text, add scanner.nextLine() because it adds \n
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = scanner.nextInt();
        System.out.println("Your age is " + age);
        scanner.nextLine();

        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.println("Hello " + name);

        System.out.print("Enter your grade: ");
        double grade = scanner.nextDouble();
        System.out.println("Your gpa is " + grade);

        System.out.print("Are you a student? (true/false): ");
        boolean isStudent = scanner.nextBoolean();

        if (isStudent){
            System.out.println("You are a student!");
        }
        else {
            System.out.println("You are not a student!");
        }

        scanner.close();
    }
    }
