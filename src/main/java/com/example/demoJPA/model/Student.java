package com.example.demoJPA.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.context.annotation.Primary;

@Data
@Entity
public class Student {
    @Id
    private int rno;
    private String gender;
    private int age;
    private String name;
    private String technology;
}
