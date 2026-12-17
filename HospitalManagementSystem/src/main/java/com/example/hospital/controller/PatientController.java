package com.example.hospital.controller;
import com.example.hospital.model.Patient;
import com.example.hospital.repository.PatientRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api/patients")
public class PatientController {
 private final PatientRepository repository;
 public PatientController(PatientRepository repository) { this.repository=repository; }
 @PostMapping public Patient create(@RequestBody Patient value) { return repository.save(value); }
 @GetMapping public List<Patient> all() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public Patient get(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PutMapping("/<built-in function id>") public Patient update(@PathVariable Long id,@RequestBody Patient value) { value.patientId=id; return repository.save(value); }
 @DeleteMapping("/<built-in function id>") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
