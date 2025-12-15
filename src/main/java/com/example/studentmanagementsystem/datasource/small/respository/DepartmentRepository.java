package com.example.studentmanagementsystem.datasource.small.respository;


import com.example.studentmanagementsystem.datasource.small.enties.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {}
