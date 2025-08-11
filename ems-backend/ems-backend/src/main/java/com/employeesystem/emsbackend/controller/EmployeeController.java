package com.employeesystem.emsbackend.controller;

import com.employeesystem.emsbackend.entity.Employee;
import com.employeesystem.emsbackend.service.EmployeeService;
import lombok.AllArgsConstructor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping(path = "/api/emp")
@AllArgsConstructor
public class EmployeeController {
	@Autowired
    private  EmployeeService employeeService;

    @PostMapping("/add")
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
//    	if (employee.getEmail() == null || employee.getEmail().isEmpty()) {
//    	    throw new IllegalArgumentException("Email must not be null or empty");
//    	}
    	System.out.println("Incoming Employee: " + employee.getEmail());


        Employee emp = employeeService.addEmployee(employee);
        return new ResponseEntity<>(emp, HttpStatus.CREATED);
    }

    @GetMapping(path = "/{id}")
    public ResponseEntity<Employee> findEmployeeById(@PathVariable("id") Long id) {
        Employee emp = employeeService.findEmployeeById(id);
        return ResponseEntity.ok(emp);
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee() {
        List<Employee> e = employeeService.getAllEmployee();
        return ResponseEntity.ok(e);
    }

    @PutMapping("{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id,
                                                   @RequestBody Employee updateEmployee) {
        Employee emp = employeeService.updateEmployee(id, updateEmployee);
        return ResponseEntity.ok(emp);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteById(@PathVariable("id") Long id) {
        employeeService.deleteEmployeeById(id);
        return ResponseEntity.ok("Employee Deleted Successfully");
    }
//    @GetMapping("/{email}")
//    public ResponseEntity<Employee> findFirstNameAndEmail(@RequestBody String firstname,@RequestBody String email){
//        Employee emp = employeeService.findFirstNameAndEmail(firstname,email);
//        return ResponseEntity.ok(emp);
//    }
    @GetMapping("/email/{mail}")
    public ResponseEntity<Employee> findByEmployeeEmail(@PathVariable("mail") String email){
       return ResponseEntity.ok(employeeService.findEmployeeByEmail(email));
    }
    
    
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Employee loginRequest) {
        Employee employee = employeeService.findEmployeeByEmail(loginRequest.getEmail());

        if (employee == null || !employee.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid email or password");
        }

        return ResponseEntity.ok(employee);
    }
    

}
