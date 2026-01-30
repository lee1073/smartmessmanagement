package com.hostel.impl;

import java.util.List;
import java.util.Scanner;

import com.hostel.model.Student;
import com.hostel.service.StudentService;

public class HostelApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        while (true) {

            System.out.println("\n--- SMART HOSTEL MANAGEMENT SYSTEM ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    Student s = new Student();

                    System.out.print("Name: ");
                    s.setName(sc.next());

                    System.out.print("Course: ");
                    s.setCourse(sc.next());

                    System.out.print("Room No: ");
                    s.setRoomNo(sc.nextInt());

                    System.out.print("Fees: ");
                    s.setFees(sc.nextDouble());

                    System.out.println(
                        service.addStudent(s)
                        ? "Student Added Successfully"
                        : "Failed to Add Student"
                    );
                    break;

                case 2:
                    List<Student> list = service.viewStudents();
                    for (Student st : list) {
                        System.out.println(
                            st.getStudentId() + " | " +
                            st.getName() + " | " +
                            st.getCourse() + " | Room " +
                            st.getRoomNo() + " | Fees " +
                            st.getFees()
                        );
                    }
                    break;

                case 3:
                    System.out.print("Enter Student ID: ");
                    Student found = service.searchStudent(sc.nextInt());
                    if (found != null) {
                        System.out.println(
                            found.getStudentId() + " | " +
                            found.getName() + " | " +
                            found.getCourse() + " | Room " +
                            found.getRoomNo() + " | Fees " +
                            found.getFees()
                        );
                    } else {
                        System.out.println("Student Not Found");
                    }
                    break;

                case 4:
                    Student u = new Student();

                    System.out.print("Enter Student ID: ");
                    u.setStudentId(sc.nextInt());

                    System.out.print("New Name: ");
                    u.setName(sc.next());

                    System.out.print("New Course: ");
                    u.setCourse(sc.next());

                    System.out.print("New Room No: ");
                    u.setRoomNo(sc.nextInt());

                    System.out.print("New Fees: ");
                    u.setFees(sc.nextDouble());

                    System.out.println(
                        service.updateStudent(u)
                        ? "Student Updated"
                        : "Update Failed"
                    );
                    break;

                case 5:
                    System.out.print("Enter Student ID to Delete: ");
                    System.out.println(
                        service.deleteStudent(sc.nextInt())
                        ? "Student Deleted"
                        : "Delete Failed"
                    );
                    break;

                case 6:
                    System.out.println("Application Closed");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
