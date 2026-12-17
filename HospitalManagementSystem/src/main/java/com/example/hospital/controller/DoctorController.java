package com.example.hospital.controller;
import com.example.hospital.model.Doctor;
import com.example.hospital.repository.DoctorRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api/doctors")
public class DoctorController {
 private final DoctorRepository repository;
 public DoctorController(DoctorRepository repository) { this.repository=repository; }
 @PostMapping public Doctor create(@RequestBody Doctor value) { return repository.save(value); }
 @GetMapping public List<Doctor> all() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public Doctor get(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PutMapping("/<built-in function id>") public Doctor update(@PathVariable Long id,@RequestBody Doctor value) { value.doctorId=id; return repository.save(value); }
 @DeleteMapping("/<built-in function id>") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
