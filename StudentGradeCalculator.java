import java.util.Scanner;

public class StudentGradeCalculator {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("     STUDENT GRADE CALCULATOR     ");
        System.out.println("==================================");

        // Get number of subjects
        int numberOfSubjects = getNumberOfSubjects();

        // Array to store marks for each subject
        double[] marks = new double[numberOfSubjects];

        // Input marks for each subject
        inputMarks(marks, numberOfSubjects);

        // Calculate total marks
        double totalMarks = calculateTotalMarks(marks);

        // Calculate average percentage
        double averagePercentage = calculateAveragePercentage(totalMarks, numberOfSubjects);

        // Determine grade based on average percentage
        String grade = determineGrade(averagePercentage);

        // Display results
        displayResults(totalMarks, averagePercentage, grade, numberOfSubjects);

        scanner.close();
    }

    /**
     * Gets the number of subjects from the user
     * @return number of subjects
     */
    private static int getNumberOfSubjects() {
        while (true) {
            try {
                System.out.print("Enter the number of subjects: ");
                int numSubjects = Integer.parseInt(scanner.nextLine().trim());

                if (numSubjects <= 0) {
                    System.out.println("Please enter a positive number of subjects.");
                    continue;
                }

                return numSubjects;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }

    /**
     * Prompts user to input marks for each subject
     * @param marks array to store the marks
     * @param numberOfSubjects total number of subjects
     */
    private static void inputMarks(double[] marks, int numberOfSubjects) {
        System.out.println("\nEnter marks for each subject (out of 100):");

        for (int i = 0; i < numberOfSubjects; i++) {
            while (true) {
                try {
                    System.out.print("Subject " + (i + 1) + ": ");
                    double mark = Double.parseDouble(scanner.nextLine().trim());

                    if (!(mark >= 0 && mark <= 100)) { // written this way so "NaN" is refused too
                        System.out.println("Marks must be between 0 and 100. Please try again.");
                        continue;
                    }

                    marks[i] = mark;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a valid number.");
                }
            }
        }
    }

    /**
     * Calculates the total marks by summing all subject marks
     * @param marks array containing marks for each subject
     * @return total marks
     */
    private static double calculateTotalMarks(double[] marks) {
        double total = 0.0;
        for (double mark : marks) {
            total += mark;
        }
        return total;
    }

    /**
     * Calculates the average percentage
     * @param totalMarks total marks obtained
     * @param numberOfSubjects number of subjects
     * @return average percentage
     */
    private static double calculateAveragePercentage(double totalMarks, int numberOfSubjects) {
        return totalMarks / numberOfSubjects;
    }

    /**
     * Determines the grade based on the average percentage
     * @param averagePercentage the calculated average percentage
     * @return corresponding grade
     */
    private static String determineGrade(double averagePercentage) {
        if (averagePercentage >= 90) {
            return "A+";
        } else if (averagePercentage >= 80) {
            return "A";
        } else if (averagePercentage >= 70) {
            return "B";
        } else if (averagePercentage >= 60) {
            return "C";
        } else if (averagePercentage >= 50) {
            return "D";
        } else if (averagePercentage >= 40) {
            return "E";
        } else {
            return "F";
        }
    }

    /**
     * Displays the final results to the user
     * @param totalMarks total marks obtained
     * @param averagePercentage average percentage achieved
     * @param grade corresponding grade
     * @param numberOfSubjects number of subjects
     */
    private static void displayResults(double totalMarks, double averagePercentage, String grade, int numberOfSubjects) {
        System.out.println("\n==================================");
        System.out.println("           RESULTS                ");
        System.out.println("==================================");
        System.out.printf("Total Marks: %.2f out of %d\n", totalMarks, numberOfSubjects * 100);
        System.out.printf("Average Percentage: %.2f%%\n", averagePercentage);
        System.out.println("Grade: " + grade);

        // Add some feedback based on grade
        System.out.println("\n--- Feedback ---");
        switch (grade) {
            case "A+":
                System.out.println("Outstanding performance! Keep up the excellent work!");
                break;
            case "A":
                System.out.println("Excellent job! You're doing great!");
                break;
            case "B":
                System.out.println("Good work! Aim higher next time!");
                break;
            case "C":
                System.out.println("Fair performance. With more effort, you can improve!");
                break;
            case "D":
                System.out.println("Below average. Review your studies and seek help if needed.");
                break;
            case "E":
                System.out.println("Need improvement. Focus on understanding the fundamentals.");
                break;
            case "F":
                System.out.println("Failed. Don't get discouraged - use this as motivation to study harder!");
                break;
        }

        System.out.println("\n==================================");
    }
}
