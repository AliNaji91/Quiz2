package com.example.quiz2.Model;


import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Valid
public class Teacher {


    @NotEmpty(message = "id:cannot be null")
    private String id;

    @NotEmpty(message = "name:cannot be null")
    @Size(min = 3 , message = "name:cannot length be less 3 ")
    @Pattern(regexp = "^[a-zA-Z]+$" , message = "name: only letters")
    private String name;

    @NotNull(message = "salary:cannot be null")
    @Min(value = 5000 , message = "salary:cannot be less 5000")
    private int salary;


}
