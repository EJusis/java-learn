package basics.syntax;

public class BasicSyntaxExercises {
    static void main() {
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
