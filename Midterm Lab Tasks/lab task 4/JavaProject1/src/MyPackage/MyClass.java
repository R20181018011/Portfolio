package MyPackage;

/**
 * Utility class providing conversion, math, and number-checking helper methods.
 */
public class MyClass {

    /**
     * Converts a temperature from Celsius to Fahrenheit.
     *
     * @param celsius temperature in degrees Celsius
     * @return equivalent temperature in degrees Fahrenheit
     */
    public static double celsiusToFahrenheit(double celsius) {
        return (celsius * 1.8) + 32;
    }

    /**
     * Checks whether the given integer is even.
     *
     * @param number the integer to check
     * @return {@code true} if {@code number} is divisible by 2; {@code false} otherwise
     */
    public static boolean isEven(int number) {
        return number % 2 == 0;
    }

    /**
     * Converts a length in inches to centimeters and prints the formatted result.
     *
     * @param inches length value in inches
     */
    public static void inchesToCm(double inches) {
        double centimeters = inches * 2.4;
        System.out.printf("The converted centimeters value is: %.2f cm%n", centimeters);
    }

    /**
     * Computes the area of a rectangle.
     *
     * @param length rectangle length
     * @param width  rectangle width
     * @return area ({@code length * width})
     */
    public static double areaOfRectangle(double length, double width) {
        return length * width;
    }

    /**
     * Recursively calculates the sum of all integers between two bounds (inclusive).
     *
     * @param startNumber first bound of the range
     * @param endNumber   second bound of the range
     * @return sum of all integers from the lower bound through the upper bound
     */
    public static int addRangeOfNumbers(int startNumber, int endNumber) {
        // Ensure startNumber <= endNumber so the recursion terminates
        if (startNumber > endNumber) {
            int temporary = startNumber;
            startNumber = endNumber;
            endNumber = temporary;
        }
        // Base case: single-element range
        if (startNumber == endNumber) {
            return startNumber;
        }
        // Recursive step: add current startNumber and sum the remaining range
        return startNumber + addRangeOfNumbers(startNumber + 1, endNumber);
    }

}
