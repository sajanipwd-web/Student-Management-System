package Version1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        StudentManagementSystem system = new StudentManagementSystem();

        int choice;

        do {

            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = input.nextInt();


            switch(choice) {

                case 1:

                    input.nextLine();

                    System.out.print("Enter Student ID: ");
                    String id = input.nextLine();

                    System.out.print("Enter Name: ");
                    String name = input.nextLine();

                    System.out.print("Enter Age: ");
                    int age = input.nextInt();

                    input.nextLine();

                    System.out.print("Enter Course: ");
                    String course = input.nextLine();


                    Student student = new Student(id, name, age, course);

                    system.addStudent(student);

                    break;


                case 2:

                    system.viewStudents();

                    break;


                case 3:

                    input.nextLine();

                    System.out.print("Enter Student ID to search: ");
                    String searchId = input.nextLine();

                    system.searchStudent(searchId);

                    break;


                case 4:

                    input.nextLine();

                    System.out.print("Enter Student ID to delete: ");
                    String deleteId = input.nextLine();

                    system.deleteStudent(deleteId);

                    break;


                case 5:

                    System.out.println("Exiting system...");
                    break;


                default:

                    System.out.println("Invalid choice!");

            }

        } while(choice != 5);


        input.close();
    }
}