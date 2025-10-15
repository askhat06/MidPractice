package com.example.CourseMan.repository;

import com.example.CourseMan.model.Course;
import org.springframework.stereotype.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
@Repository
public interface CourseRepository extends JpaRepository<Course, Long>{
}
