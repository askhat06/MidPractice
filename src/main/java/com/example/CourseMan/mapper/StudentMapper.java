package com.example.CourseMan.mapper;

import com.example.CourseMan.model.Student;
import com.example.CourseMan.model.Course;
import com.example.CourseMan.dto.StudentDTO;
import org.springframework.stereotype.Component;

@Component
public class StudentMapper {
    public StudentDTO toDto(Student s){
        Long courseId = (s.getCourse() != null) ? s.getCourse().getId() : null;
        return new StudentDTO(s.getId(), s.getFullName(), s.getAge(), courseId);
    }
}
