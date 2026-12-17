package com.example.hospital.model;
import jakarta.persistence.*;
@Entity
public class Appointment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long appointmentId; public Long patientId; public Long doctorId; public java.time.LocalDate appointmentDate; public java.time.LocalTime appointmentTime; public String reason; public String status="BOOKED"; public java.time.LocalDateTime createdAt=java.time.LocalDateTime.now();
}
