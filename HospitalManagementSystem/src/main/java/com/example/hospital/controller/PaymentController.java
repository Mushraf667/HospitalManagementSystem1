package com.example.hospital.controller;
import com.example.hospital.model.Payment;
import com.example.hospital.repository.PaymentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api/payments")
public class PaymentController {
 private final PaymentRepository repository;
 public PaymentController(PaymentRepository repository) { this.repository=repository; }
 @PostMapping public Payment create(@RequestBody Payment value) { return repository.save(value); }
 @GetMapping public List<Payment> all() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public Payment get(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PutMapping("/<built-in function id>") public Payment update(@PathVariable Long id,@RequestBody Payment value) { value.paymentId=id; return repository.save(value); }
 @DeleteMapping("/<built-in function id>") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
