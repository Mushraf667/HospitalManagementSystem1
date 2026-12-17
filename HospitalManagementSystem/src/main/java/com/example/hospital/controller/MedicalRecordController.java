package com.example.hospital.controller;
import com.example.hospital.model.MedicalRecord;
import com.example.hospital.repository.MedicalRecordRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api/medical-records")
public class MedicalRecordController {
 private final MedicalRecordRepository repository;
 public MedicalRecordController(MedicalRecordRepository repository) { this.repository=repository; }
 @PostMapping public MedicalRecord create(@RequestBody MedicalRecord value) { return repository.save(value); }
 @GetMapping public List<MedicalRecord> all() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public MedicalRecord get(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PutMapping("/<built-in function id>") public MedicalRecord update(@PathVariable Long id,@RequestBody MedicalRecord value) { value.recordId=id; return repository.save(value); }
 @DeleteMapping("/<built-in function id>") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
