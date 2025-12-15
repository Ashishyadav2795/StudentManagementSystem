package com.example.studentmanagementsystem.datasource.small.enties;

import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "instructors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Instructor {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
}
