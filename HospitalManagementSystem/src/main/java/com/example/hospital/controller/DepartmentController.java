package com.example.hospital.controller;
import com.example.hospital.model.Department;
import com.example.hospital.repository.DepartmentRepository;
import org.springframework.web.bind.annotation.*;
import java.util.*;
@RestController
@CrossOrigin(origins="*")
@RequestMapping("/api/departments")
public class DepartmentController {
 private final DepartmentRepository repository;
 public DepartmentController(DepartmentRepository repository) { this.repository=repository; }
 @PostMapping public Department create(@RequestBody Department value) { return repository.save(value); }
 @GetMapping public List<Department> all() { return repository.findAll(); }
 @GetMapping("/<built-in function id>") public Department get(@PathVariable Long id) { return repository.findById(id).orElseThrow(); }
 @PutMapping("/<built-in function id>") public Department update(@PathVariable Long id,@RequestBody Department value) { value.departmentId=id; return repository.save(value); }
 @DeleteMapping("/<built-in function id>") public void delete(@PathVariable Long id) { repository.deleteById(id); }
}
