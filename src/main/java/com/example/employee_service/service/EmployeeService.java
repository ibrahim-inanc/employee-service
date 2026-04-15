package com.example.employee_service.service;

import com.example.employee_service.entity.Employee;
import com.example.employee_service.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final EmployeeRepository employeeRepository;


    // Kayıt İşlemi
    public Employee saveEmployee(Employee employee) {
        return employeeRepository.save(employee);
    }

   // Tüm Çalışanları Getirme

    public List<Employee> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        return employees;
    }

    // ID Göre Çalışanı Güncelleme

    public Employee updateEmployee(Long id, Employee employee) {
        Employee existingEmployee = employeeRepository.findById(id).orElseThrow(()->new RuntimeException("Employee not found"));
        existingEmployee.setName(employee.getName());
        existingEmployee.setSurname(employee.getSurname());
        existingEmployee.setBirthDate(employee.getBirthDate());
        existingEmployee.setGender(employee.getGender());
       return employeeRepository.save(existingEmployee);
    }

    // Silme işlemi
    @DeleteMapping
    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }
}
