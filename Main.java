
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Student[] students = new Student[100];

        int count = 0;
        int choice;

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Marks");
            System.out.println("5. Find Topper");
            System.out.println("6. Display Passed Students");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                // 1. Add Student
                case 1:

                    if (count == 100) {
                        System.out.println("Student array is full.");
                        break;
                    }

                    System.out.print("Enter Student ID: ");
                    int id = sc.nextInt();

                    if (id <= 0) {
                        System.out.println("ID must be positive.");
                        break;
                    }

                    // Check duplicate ID
                    boolean duplicate = false;

                    for (int i = 0; i < count; i++) {
                        if (students[i].getId() == id) {
                            duplicate = true;
                            break;
                        }
                    }

                    if (duplicate) {
                        System.out.println("Student ID already exists.");
                        break;
                    }

                    sc.nextLine();

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    if (name.isBlank()) {
                        System.out.println("Name cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    if (department.isBlank()) {
                        System.out.println("Department cannot be empty.");
                        break;
                    }

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    if (marks < 0 || marks > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                        break;
                    }

                    students[count] = new Student(id, name, department, marks);

                    count++;

                    System.out.println("Student added successfully.");

                    break;


                // 2. Display All Students
                case 2:

                    if (count == 0) {
                        System.out.println("No student records found.");
                    } else {

                        System.out.println("\n===== STUDENT DETAILS =====");

                        for (int i = 0; i < count; i++) {

                            students[i].display();

                            System.out.println("--------------------");
                        }
                    }

                    break;


                // 3. Search Student
                case 3:

                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {

                        if (students[i].getId() == id) {

                            System.out.println("Student found:");

                            students[i].display();

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;


                // 4. Update Marks
                case 4:

                    System.out.print("Enter Student ID: ");
                    id = sc.nextInt();

                    found = false;

                    for (int i = 0; i < count; i++) {

                        if (students[i].getId() == id) {

                            System.out.print("Enter New Marks: ");
                            marks = sc.nextDouble();

                            if (marks >= 0 && marks <= 100) {

                                students[i].setMarks(marks);

                                System.out.println("Marks updated successfully.");
                                System.out.println("Updated Marks: " + students[i].getMarks());

                            } else {
                                System.out.println("Invalid marks.");
                            }

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student not found.");
                    }

                    break;


                // 5. Find Topper
                case 5:

                    if (count == 0) {
                        System.out.println("No student records found.");
                    } else {

                        int topper = 0;

                        for (int i = 1; i < count; i++) {

                            if (students[i].getMarks() > students[topper].getMarks()) {
                                topper = i;
                            }
                        }

                        System.out.println("\n===== TOPPER DETAILS =====");

                        students[topper].display();
                    }

                    break;


                // 6. Display Passed Students
                case 6:

                    if (count == 0) {
                        System.out.println("No student records found.");
                    } else {

                        boolean passed = false;

                        System.out.println("\n===== PASSED STUDENTS =====");

                        for (int i = 0; i < count; i++) {

                            if (students[i].isPassed()) {

                                students[i].display();

                                System.out.println("--------------------");

                                passed = true;
                            }
                        }

                        if (!passed) {
                            System.out.println("No students have passed.");
                        }
                    }

                    break;


                // 7. Exit
                case 7:

                    System.out.println("Exiting Student Management System.");
                    System.out.println("Thank you!");

                    sc.close();
                    return;


                default:

                    System.out.println("Invalid choice. Try again.");

            }
        }
    }
}
