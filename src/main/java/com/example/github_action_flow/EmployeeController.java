package com.example.github_action_flow;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final List<Employee> employees = new ArrayList<>();

  public EmployeeController() {
            resetEmployees();

    }

    // CREATE
    @PostMapping
    public Employee createEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return employee;
    }

    // READ ALL
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // READ BY ID
    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return employees.stream()
                .filter(emp -> emp.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Employee updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee updatedEmployee) {

        for (Employee emp : employees) {
            if (emp.getId().equals(id)) {
                emp.setName(updatedEmployee.getName());
                emp.setSalary(updatedEmployee.getSalary());
                return emp;
            }
        }

        return null;
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable Long id) {

        boolean removed = employees.removeIf(
                emp -> emp.getId().equals(id)
        );

        return removed
                ? "Employee deleted successfully"
                : "Employee not found";
    }

    public void resetEmployees() {
        employees.clear();

        employees.add(new Employee(101L, "Ravi", 50000));
        employees.add(new Employee(102L, "Kumar", 60000));
        employees.add(new Employee(103L, "David", 70000));
    }
}