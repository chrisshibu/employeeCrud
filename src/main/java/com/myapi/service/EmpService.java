package com.myapi.service;

import com.myapi.repository.EmpRepository;
import com.myapi.entity.Employee;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class EmpService {
    private final EmpRepository empRepository;
    public EmpService(EmpRepository empRepository){
        this.empRepository = empRepository;
    }
    public List<Employee> getAllEmployees(){
        return empRepository.findAll();
    }
    public Employee getEmployeeById(Long id){
        return empRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Employee not found with id: " + id ));
    }
    public Employee createEmployee(Employee employee){
        return empRepository.save(employee);
    }
    public Employee updateEmployee(Long id,Employee updatedEmployee){
        return empRepository.findById(id)
                .map(emp->{
                    emp.setName(updatedEmployee.getName());
                    emp.setDepartment(updatedEmployee.getDepartment());
                    emp.setSalary(updatedEmployee.getSalary());
                    return empRepository.save(emp);
                })
                .orElseThrow(()-> new RuntimeException("Employee not found with id:" + id));
    }
    public void deleteEmployee(Long id){
        empRepository.deleteById(id);
    }
}
