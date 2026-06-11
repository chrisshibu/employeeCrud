package com.myapi.controller;

import com.myapi.entity.Employee;
import com.myapi.service.EmpService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmpController {
    private final EmpService empService;

    public EmpController(EmpService empService){
        this.empService = empService;
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployees(){
        return ResponseEntity.ok(empService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity <Employee> getEmployeeById(@PathVariable  Long id){
        return ResponseEntity.ok(empService.getEmployeeById(id));
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@Valid @RequestBody Employee employee){
        return ResponseEntity.ok(empService.createEmployee(employee));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long id,@Valid @RequestBody Employee employee){
        return ResponseEntity.ok(empService.updateEmployee(id,employee));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployeeById(@PathVariable Long id){
        empService.deleteEmployee(id);
        return ResponseEntity.noContent().build();
    }
}
