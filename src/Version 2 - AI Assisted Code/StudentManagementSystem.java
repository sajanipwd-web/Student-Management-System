package Version2;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentManagementSystem {

    private ArrayList<Student> students;
    private Scanner scanner;

    public StudentManagementSystem() {
        students = new ArrayList<>();
        scanner = new Scanner(System.in);
    }


    public void addStudent() {

        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Age: ");
        int age = Integer.parseInt(scanner.nextLine());

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();


        Student student = new Student(id, name, age, course);
        students.add(student);

        System.out.println("Student added successfully!");
    }


    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }


    public void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentId().equals(id)) {
                student.displayStudent();
                return;
            }
        }

        System.out.println("Student not found.");
    }


    public void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();

        for (Student student : students) {

            if (student.getStudentId().equals(id)) {

                students.remove(student);
                System.out.println("Student deleted successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }


    public void menu() {

        while (true) {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            int choice = Integer.parseInt(scanner.nextLine());


            switch(choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}