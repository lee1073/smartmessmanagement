package com.hostel.service;

import java.util.List;

import com.hostel.dao.StudentDAO;
import com.hostel.model.Student;

public class StudentService {

    StudentDAO dao = new StudentDAO();

    public boolean addStudent(Student s) {
        if (s.getFees() <= 0) {
            System.out.println("Invalid fee amount");
            return false;
        }
        return dao.insertStudent(s);
    }

    public List<Student> viewStudents() {
        return dao.getAllStudents();
    }

    public Student searchStudent(int id) {
        return dao.getStudentById(id);
    }

    public boolean updateStudent(Student s) {
        return dao.updateStudent(s);
    }

    public boolean deleteStudent(int id) {
        return dao.deleteStudent(id);
    }
}
