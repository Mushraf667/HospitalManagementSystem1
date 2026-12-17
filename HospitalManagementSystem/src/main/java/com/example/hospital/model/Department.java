package com.example.hospital.model;
import jakarta.persistence.*;
@Entity
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long departmentId; public String departmentName; public String description; public Integer floorNumber; public String departmentStatus="ACTIVE";
}
