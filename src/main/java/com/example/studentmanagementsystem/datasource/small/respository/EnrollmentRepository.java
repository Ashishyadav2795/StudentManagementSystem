package com.example.studentmanagementsystem.datasource.small.respository;

import com.example.studentmanagementsystem.datasource.small.enties.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {}
