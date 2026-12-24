package com.example.quiz2.Controller;


import com.example.quiz2.API.ApiResponse;
import com.example.quiz2.Model.Student;
import com.example.quiz2.Model.Teacher;
import com.example.quiz2.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/teacher")
public class TeacherController {

    private final TeacherService teacherService;



    @GetMapping("/get/all")
    public ResponseEntity<?> getAllTeacher(){
        ArrayList<Teacher> teachers = teacherService.getAllTeacher();
        return ResponseEntity.status(200).body(teachers);
    }


    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher, Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher added."));
    }


    @PutMapping("/ubdated/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id , @RequestBody @Valid Teacher teacher , Errors errors){
        if (errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(message);
        }
        boolean isUpdated = teacherService.updateTeacher(id, teacher);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Teacher updated."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        boolean isDeleted = teacherService.deleteTeacher(id);
        if (isDeleted){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted."));
        }
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }



    @GetMapping("/get/{id}")
    public ResponseEntity<?> searchById(@PathVariable String id){
        Teacher isFound = teacherService.byId(id);
        if (isFound == null){
            return ResponseEntity.status(400).body(new ApiResponse("id not found"));
        }
        return ResponseEntity.status(200).body(isFound);
    }


    


}
