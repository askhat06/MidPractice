package com.example.CourseMan.dto;

import jakarta.persistence.*;
import com.example.CourseMan.model.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class StudentDTO {
    private Long id;
    private String fullName;
    private int age;
    private Long courseId;
}
