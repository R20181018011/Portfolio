import java.util.Scanner;

public class StudentGradeMan {

    // student information
    public static void studInfo(String studentNumber, String studentName, String course, String yearLevel) {
        System.out.println("----------------------------------------");
        System.out.println("Student Number       : " + studentNumber);
        System.out.println("Student Name        : " + studentName);
        System.out.println("Course              : " + course);
        System.out.println("Year Level          : " + yearLevel);
        System.out.println("----------------------------------------");
    }

    // grades for the average
    public static double getAverage(Scanner sc) {
        System.out.println("Enter Grades:");
        System.out.print("Grade 1              : ");
        double grade1 = sc.nextDouble();
        System.out.print("Grade 2              : ");
        double grade2 = sc.nextDouble();
        System.out.print("Grade 3              : ");
        double grade3 = sc.nextDouble();
        return (grade1 + grade2 + grade3) / 3;
    }

    // average to letter or numeric grade
    public static String getEquiv(double avegrade, String gradetype) {
        String equivalent;

        switch (gradetype.toUpperCase()) {
            case "L": // Letter grade
                if (avegrade >= 90 && avegrade <= 100) {
                    equivalent = "A";
                } else if (avegrade >= 83) {
                    equivalent = "B";
                } else if (avegrade >= 75) {
                    equivalent = "C";
                } else if (avegrade >= 66) {
                    equivalent = "D";
                } else {
                    equivalent = "F";
                }
                break;

            case "N": // Numeric grade
                if (avegrade >= 96 && avegrade <= 100) {
                    equivalent = "4.00";
                } else if (avegrade >= 90) {
                    equivalent = "3.50";
                } else if (avegrade >= 84) {
                    equivalent = "3.00";
                } else if (avegrade >= 77) {
                    equivalent = "2.50";
                } else if (avegrade >= 70) {
                    equivalent = "2.00";
                } else {
                    equivalent = "1.00";
                }
                break;

            default:
                equivalent = "Invalid grade type";
        }
        return equivalent;
    }

    // students remark
    public static String getRemark(double avegrade) {
        if (avegrade >= 60) {
            return "You Passed yipee!";
        } else {
            return "You Failed.";
        }
    }

    // student details and grade result
    public static void displayResult(String studentNumber, String studentName, String course,
            String yearLevel, double avegrade, String gradetype) {
        System.out.println("----------------------------------------");
        System.out.println("Student Details       : " + studentNumber + " " + course + " " + yearLevel);
        System.out.println("Full Name             : " + studentName);
        System.out.println("----------------------------------------");
        System.out.printf("Average is            : %.2f%n", avegrade);

        if (gradetype.equalsIgnoreCase("L")) {
            System.out.println("Letter Grade is       : " + getEquiv(avegrade, gradetype));
        } else if (gradetype.equalsIgnoreCase("N")) {
            System.out.println("Numeric Grade is      : " + getEquiv(avegrade, gradetype));
        } else {
            System.out.println("Invalid grade option.");
        }

        System.out.println("Remarks               : " + getRemark(avegrade));
        System.out.println("----------------------------------------");
    }

    // Main method to call the methods
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Student Number: ");
        String studentNumber = sc.nextLine();
        System.out.print("Student Name: ");
        String studentName = sc.nextLine();
        System.out.print("Course: ");
        String course = sc.nextLine();
        System.out.print("Year Level: ");
        String yearLevel = sc.nextLine();

        studInfo(studentNumber, studentName, course, yearLevel);
        double average = getAverage(sc);

        System.out.print("Display Letter Grade or Numeric Grade [L/N]: ");
        String gradetype = sc.next();

        displayResult(studentNumber, studentName, course, yearLevel, average, gradetype);
        sc.close();
    }
}
