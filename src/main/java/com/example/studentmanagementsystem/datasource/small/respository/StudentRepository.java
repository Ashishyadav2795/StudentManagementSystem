package com.example.studentmanagementsystem.datasource.small.respository;


import com.example.studentmanagementsystem.datasource.small.enties.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {}
