package com.example.quiz2.Controller;


import com.example.quiz2.API.ApiResponse;
import com.example.quiz2.Model.Student;
import com.example.quiz2.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/get/all")
    public ResponseEntity<?> getAllStudent(){
        ArrayList<Student> students = studentService.getAllStudent();
        return ResponseEntity.status(200).body(students);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student added."));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id, @RequestBody @Valid Student student ,Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdate = studentService.updateStudent(id, student);
        if (isUpdate){
            return ResponseEntity.status(200).body(new ApiResponse("Student updated."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        boolean isDeleted = studentService.deleteStudent(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }



    @GetMapping("/get/{name}")
    public ResponseEntity<?> searchByName(@PathVariable String name){
        Student isFound = studentService.searchByName(name);
        if (isFound == null){
            return ResponseEntity.status(400).body(new ApiResponse("Name not found"));
        }
        return ResponseEntity.status(200).body(isFound);
    }

    @GetMapping("/get/{major}")
    public ResponseEntity<?> byMajor(@PathVariable String major){
        ArrayList<Student> bymajors = studentService.ByMajor(major);
        if (bymajors==null){
            return ResponseEntity.status(400).body(new ApiResponse("Major not found"));
        }
        return ResponseEntity.status(200).body(bymajors);
    }






}
