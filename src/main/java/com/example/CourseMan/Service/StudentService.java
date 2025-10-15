package com.example.CourseMan.Service;

import org.springframework.stereotype.Service;
import com.example.CourseMan.dto.StudentDTO;
import java.util.List;

@Service
public interface StudentService {
    List<StudentDTO> getAll();

}
