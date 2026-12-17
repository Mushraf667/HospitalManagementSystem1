package com.example.hospital.controller;
import com.example.hospital.model.Appointment;
import com.example.hospital.repository.AppointmentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api/appointments")
public class AppointmentController {
 private final AppointmentRepository repository;
 public AppointmentController(AppointmentRepository repository) { this.repository=repository; }
 @PostMapping public Appointment create(@RequestBody Appointment value) { return repository.save(value); }
 @GetMapping public List<Appointment> all() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public Appointment get(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PutMapping("/<built-in function id>") public Appointment update(@PathVariable Long id,@RequestBody Appointment value) { value.appointmentId=id; return repository.save(value); }
 @DeleteMapping("/<built-in function id>") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
