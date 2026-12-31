import java.io.*;
import java.util.*;

public class StudentManagementSystem {

    // Inner class for Student
    static class Student {
        private String name;
        private String rollNumber;
        private String grade;
        private String email;

        public Student(String name, String rollNumber, String grade, String email) {
            this.name = name;
            this.rollNumber = rollNumber;
            this.grade = grade;
            this.email = email;
        }

        public String getName() { return name; }
        public String getRollNumber() { return rollNumber; }
        public String getGrade() { return grade; }
        public String getEmail() { return email; }

        public void setName(String name) { this.name = name; }
        public void setRollNumber(String rollNumber) { this.rollNumber = rollNumber; }
        public void setGrade(String grade) { this.grade = grade; }
        public void setEmail(String email) { this.email = email; }

        @Override
        public String toString() {
            return "Name: " + name +
                    ", Roll Number: " + rollNumber +
                    ", Grade: " + grade +
                    ", Email: " + email;
        }
    }

    private static List<Student> students = new ArrayList<>();
    private static final String FILE_NAME = "students.txt";

    // Main method: entry point
    public static void main(String[] args) {
        loadFromFile();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== STUDENT MANAGEMENT SYSTEM ===");

        while (true) {
            System.out.println("\nMENU:");
            System.out.println("1. Add New Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student by Roll Number");
            System.out.println("4. Display All Students");
            System.out.println("5. Edit Student Information");
            System.out.println("6. Exit");

            System.out.print("Choose an option (1-6): ");
            int choice = getValidInt(scanner);

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    removeStudent(scanner);
                    break;
                case 3:
                    searchStudent(scanner);
                    break;
                case 4:
                    displayAllStudents();
                    break;
                case 5:
                    editStudent(scanner);
                    break;
                case 6:
                    System.out.println("Exiting application. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option. Please choose 1-6.");
            }
        }
    }

    // Add a new student
    private static void addStudent(Scanner scanner) {
        String name = getNonEmptyInput(scanner, "Enter student name: ");
        String rollNumber = getNonEmptyInput(scanner, "Enter roll number: ");
        String grade = getNonEmptyInput(scanner, "Enter grade: ");
        String email = getNonEmptyInput(scanner, "Enter email: ");

        if (!email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format. Student NOT added.");
            return;
        }

        // Check duplicate roll number
        if (findStudentByRollNumber(rollNumber) != null) {
            System.out.println("A student with this roll number already exists.");
            return;
        }

        students.add(new Student(name, rollNumber, grade, email));
        saveToFile();
        System.out.println("Student added successfully.");
    }

    // Remove a student by roll number
    private static void removeStudent(Scanner scanner) {
        String rollNumber = getNonEmptyInput(scanner, "Enter roll number to remove: ");
        Student toRemove = findStudentByRollNumber(rollNumber);
        if (toRemove != null) {
            students.remove(toRemove);
            saveToFile();
            System.out.println("Student removed successfully.");
        } else {
            System.out.println("Student with roll number " + rollNumber + " not found.");
        }
    }

    // Search student by roll number
    private static void searchStudent(Scanner scanner) {
        String rollNumber = getNonEmptyInput(scanner, "Enter roll number to search: ");
        Student student = findStudentByRollNumber(rollNumber);
        if (student != null) {
            System.out.println("\nFound Student:");
            System.out.println(student);
        } else {
            System.out.println("No student found with roll number: " + rollNumber);
        }
    }

    // Display all students
    private static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students registered yet.");
        } else {
            System.out.println("\n=== ALL STUDENTS ===");
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    // Edit student information
    private static void editStudent(Scanner scanner) {
        String rollNumber = getNonEmptyInput(scanner, "Enter roll number to edit: ");
        Student student = findStudentByRollNumber(rollNumber);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current Info: " + student);
        String newName = getOptionalInput(scanner, "Enter new name (or press Enter to keep current): ");
        if (newName.isEmpty()) newName = student.getName();

        String newGrade = getOptionalInput(scanner, "Enter new grade (or press Enter to keep current): ");
        if (newGrade.isEmpty()) newGrade = student.getGrade();

        String newEmail = getOptionalInput(scanner, "Enter new email (or press Enter to keep current): ");
        if (newEmail.isEmpty()) {
            newEmail = student.getEmail();
        } else if (!newEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            System.out.println("Invalid email format. Update canceled.");
            return;
        }

        student.setName(newName);
        student.setGrade(newGrade);
        student.setEmail(newEmail);
        saveToFile();
        System.out.println("Student information updated.");
    }

    // Helper: Find student by roll number
    private static Student findStudentByRollNumber(String rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber().equals(rollNumber)) {
                return s;
            }
        }
        return null;
    }

    // Save all students to file
    private static void saveToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.println(s.getName() + "," + s.getRollNumber() + "," + s.getGrade() + "," + s.getEmail());
            }
        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    // Load students from file at startup
    private static void loadFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", 4);
                if (parts.length == 4) {
                    students.add(new Student(parts[0], parts[1], parts[2], parts[3]));
                }
            }
        } catch (FileNotFoundException e) {
            // File doesn't exist yet: that's okay
        } catch (IOException e) {
            System.out.println("Error loading data: " + e.getMessage());
        }
    }

    // Helper: Get valid integer input
    private static int getValidInt(Scanner scanner) {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    // Helper: Ask until something is typed. Commas are refused because they separate the fields in the file
    private static String getNonEmptyInput(Scanner scanner, String prompt) {
        while (true) {
            String input = getOptionalInput(scanner, prompt);
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This can't be empty.");
        }
    }

    // Helper: Get input that may be left empty, used when editing
    private static String getOptionalInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.contains(",")) {
                return input;
            }
            System.out.println("Please don't use commas.");
        }
    }
}
