package com.example.studentmanagementsystem.datasource.small.respository;


import com.example.studentmanagementsystem.datasource.small.enties.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {}
