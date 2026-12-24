package com.example.quiz2.Service;

import com.example.quiz2.Model.Teacher;
import org.springframework.beans.factory.config.BeanFactoryPostProcessor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    private final BeanFactoryPostProcessor forceAutoProxyCreatorToUseClassProxying;
    ArrayList<Teacher> teachers = new ArrayList<>();

    public TeacherService(BeanFactoryPostProcessor forceAutoProxyCreatorToUseClassProxying) {
        this.forceAutoProxyCreatorToUseClassProxying = forceAutoProxyCreatorToUseClassProxying;
    }


    public ArrayList<Teacher> getAllTeacher(){
        return teachers;
    }

    public void addTeacher(Teacher teacher){
        teachers.add(teacher);
    }

    public boolean updateTeacher(String id , Teacher teacher){
        for (int i =0;i<teachers.size();i++){
            if (teachers.get(i).getId().equals(id)){
                teachers.add(i,teacher);
                return true;
            }
        }
        return false;
    }


    public boolean deleteTeacher(String id){
        for (int i = 0; i< teachers.size();i++){
            if (teachers.get(i).getId().equals(id)){
                teachers.remove(i);
                return true;
            }
        }
        return false;
    }


    public Teacher byId(String id){
        for (Teacher teacher:teachers){
            if (teacher.getId().equals(id)){
                return teacher;
            }
        }
        return null;
    }


    public ArrayList<Teacher> bySalary(int salary){
        ArrayList<Teacher> aboveSalary = new ArrayList<>();
        for (Teacher teacher:teachers){
            if (teacher.getSalary() <= salary){
                aboveSalary.add(teacher);
            }
        }
        return aboveSalary;
    }
}
