package com.example.hospital.model;
import jakarta.persistence.*;
@Entity
public class Payment {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
 public Long paymentId; public Long patientId; public Long appointmentId; public java.math.BigDecimal amount; public String paymentMethod; public String paymentStatus="PENDING"; public java.time.LocalDateTime transactionDate=java.time.LocalDateTime.now();
}
