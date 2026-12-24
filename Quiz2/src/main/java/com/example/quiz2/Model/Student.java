package com.example.quiz2.Model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Valid
public class Student {


    @NotEmpty(message = "id: cannot be empty")
    private String id;

    @NotEmpty(message = "name: cannot be empty")
    @Size(min = 3 , message = "name:cannot length be less 3 ")
    @Pattern(regexp = "^[a-zA-Z]+$" , message = "name: only letters")
    private String name;

    @NotNull(message = "age: cannot be null")
    @Min(value = 15 , message = "age: should be more than 14")
    private int age;

    @NotEmpty(message = "major: cannot be null")
    @Pattern(regexp = "^(Cybersecurity|ِِEngineering|Since)$", message = "major: only Cybersecurity,ِِEngineering or Since")
    private String major;

}
