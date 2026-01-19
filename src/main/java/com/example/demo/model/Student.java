package com.example.demo.model;
import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {
    @Id
    @Column(name = "stu-id")
    private  Integer id;
    @Column(name = "stu-name")
    private String name;
    @Column(name = "stu-age")
    private Integer age;
    @Column(name = "stu-phoneNumber", unique = true)
    private String phoneNumber;
}
