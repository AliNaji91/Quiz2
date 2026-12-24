package com.example.quiz2.Service;

import com.example.quiz2.Model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {

    ArrayList<Student> students = new ArrayList<>();

    public ArrayList<Student> getAllStudent(){
        return students;
    }


    public void addStudent(Student student){
        students.add(student);
    }

    public boolean updateStudent(String id ,Student student){
        for (int i=0;i<students.size();i++){
            if (students.get(i).getId().equals(id)){
                students.set(i , student);
                return true;
            }
        }
        return false;
    }


    public boolean deleteStudent(String id){
        for (Student student:students){
            if (student.getId().equals(id)){
                students.remove(student);
                return true;
            }
        }
        return false;
    }


    public Student searchByName(String name){
        for (int i = 0;i<students.size();i++){
            if (students.get(i).getName().equalsIgnoreCase(name)){
                return students.get(i);
            }
        }
        return null;
    }


    public ArrayList<Student> ByMajor(String major){
        ArrayList<Student> bymajors = new ArrayList<>();
        if (major.equalsIgnoreCase("Cybersecurity") || major.equalsIgnoreCase("Since") || major.equalsIgnoreCase("ِِEngineering")) {
            for (Student student : students) {
                if (student.getMajor().equalsIgnoreCase(major)) {
                    bymajors.add(student);
                    return bymajors;
                }
            }
        }
        return null;
    }
}
