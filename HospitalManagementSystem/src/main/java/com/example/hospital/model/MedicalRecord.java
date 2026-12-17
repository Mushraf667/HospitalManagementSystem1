package com.example.hospital.model;
import jakarta.persistence.*;
@Entity
public class MedicalRecord {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long recordId; public Long patientId; public Long doctorId; public Long appointmentId; public String symptoms; public String diagnosis; public String prescription; public String notes; public java.time.LocalDateTime recordDate=java.time.LocalDateTime.now();
}
