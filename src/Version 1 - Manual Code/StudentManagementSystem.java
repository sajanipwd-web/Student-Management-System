package Version1;

import java.util.ArrayList;

public class StudentManagementSystem {

    ArrayList<Student> students = new ArrayList<>();

    // Add student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!");
    }


    // View all students
    public void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
        } 
        else {
            for (Student student : students) {
                student.displayStudent();
            }
        }
    }


    // Search student
    public void searchStudent(String id) {

        for (Student student : students) {

            if (student.getId().equals(id)) {
                student.displayStudent();
                return;
            }
        }

        System.out.println("Student not found.");
    }


    // Delete student
    public void deleteStudent(String id) {

        for (Student student : students) {

            if (student.getId().equals(id)) {
                students.remove(student);
                System.out.println("Student deleted successfully.");
                return;
            }
        }

        System.out.println("Student not found.");
    }
}