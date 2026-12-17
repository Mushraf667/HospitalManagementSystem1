package com.example.hospital.model;
import jakarta.persistence.*;
@Entity
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long doctorId; public String doctorName; public String email; public String phone; public String specialization; public String qualification; public java.math.BigDecimal consultationFee; public Long departmentId; public String availabilityStatus="AVAILABLE";
}
