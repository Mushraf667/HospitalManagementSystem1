package com.example.hospital.model;
import jakarta.persistence.*;
@Entity
public class Patient {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long patientId; public String patientName; public String email; public String phone; public java.time.LocalDate dateOfBirth; public String gender; public String bloodGroup; public String address; public java.time.LocalDateTime registeredAt=java.time.LocalDateTime.now();
}
