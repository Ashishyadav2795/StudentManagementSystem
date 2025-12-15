package com.example.studentmanagementsystem.student.mapper;


import com.example.studentmanagementsystem.datasource.small.enties.Student;
import com.example.studentmanagementsystem.student.model.StudentDto;

public class StudentMapper {
    public static StudentDto toDto(Student s) {
        return StudentDto.builder()
                .id(s.getId())
                .firstName(s.getFirstName())
                .lastName(s.getLastName())
                .email(s.getEmail())
                .departmentId(s.getDepartment() != null ? s.getDepartment().getId() : null)
                .departmentName(s.getDepartment() != null ? s.getDepartment().getName() : null)
                .build();
    }
}
