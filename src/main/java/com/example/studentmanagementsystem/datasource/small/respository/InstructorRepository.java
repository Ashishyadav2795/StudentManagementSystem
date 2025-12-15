package com.example.studentmanagementsystem.datasource.small.respository;

import com.example.studentmanagementsystem.datasource.small.enties.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {}
