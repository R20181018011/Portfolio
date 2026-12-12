import MyPackage.MyClass;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Console application providing a menu-driven interface for utility operations
 * defined in {@link MyClass}.
 */
public class App {

    /**
     * Entry point that displays the menu and processes user selections until exit.
     *
     * @param args command-line arguments (unused)
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        // Repeat menu until the user selects 0 to exit
        while (choice != 0) {
            displayMenu();

            try {
                choice = scanner.nextInt();

                // Validate that the menu selection is within the supported range
                if (choice < 0 || choice > 5) {
                    System.out.println("Invalid choice. Please enter a number between 0 and 5.");
                    continue;
                }

                switch (choice) {
                    case 1:
                        // Convert Celsius to Fahrenheit
                        System.out.print("Enter degrees Celsius: ");
                        double celsius = scanner.nextDouble();
                        double fahrenheit = MyClass.celsiusToFahrenheit(celsius);
                        System.out.printf("Equivalent temperature: %.2f degrees Fahrenheit%n", fahrenheit);
                        break;
                    case 2:
                        // Check whether an integer is even or odd
                        System.out.print("Enter an integer: ");
                        int number = scanner.nextInt();
                        System.out.println("The number is " + (MyClass.isEven(number) ? "Even" : "Odd"));
                        break;
                    case 3:
                        // Convert inches to centimeters and display the result
                        System.out.print("Enter inches: ");
                        double inches = scanner.nextDouble();
                        MyClass.inchesToCm(inches);
                        break;
                    case 4:
                        // Calculate the area of a rectangle
                        System.out.print("Enter length: ");
                        double length = scanner.nextDouble();
                        System.out.print("Enter width: ");
                        double width = scanner.nextDouble();
                        double area = MyClass.areaOfRectangle(length, width);
                        System.out.printf("Area of the rectangle: %.2f%n", area);
                        break;
                    case 5:
                        // Sum all integers within the inclusive range
                        System.out.print("Start Num: ");
                        int startNumber = scanner.nextInt();
                        System.out.print("End Num: ");
                        int endNumber = scanner.nextInt();
                        int sum = MyClass.addRangeOfNumbers(startNumber, endNumber);
                        System.out.println("The sum of the number between " + startNumber
                                + " and " + endNumber + " is: " + sum);
                        break;
                    case 0:
                        System.out.println("Exiting the program.");
                        break;
                    default:
                        break;
                }
            } catch (InputMismatchException exception) {
                // Discard the invalid token from the input buffer before re-prompting
                System.out.println("Invalid input. Please enter a valid number.");
                scanner.nextLine();
            }
        }

        scanner.close();
    }

    /**
     * Prints the available menu options and prompts the user for a choice.
     */
    private static void displayMenu() {
        System.out.println("---------------------------------------------");
        System.out.println("          M E N U   O P T I O N S");
        System.out.println("---------------------------------------------");
        System.out.println("[1] - Temperature Converter");
        System.out.println("[2] - Even Number Checker");
        System.out.println("[3] - Inches to Centimeter Converter");
        System.out.println("[4] - Area of a Rectangle");
        System.out.println("[5] - Add Range of Numbers");
        System.out.println("[0] - Exit");
        System.out.println();
        System.out.print("Enter your Choice: ");
    }
}
