package com.employeesystem.emsbackend.controller;


import com.employeesystem.emsbackend.entity.Employee;
import com.employeesystem.emsbackend.entity.LogInRequest;
import com.employeesystem.emsbackend.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin("*")
public class LoginController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LogInRequest loginRequest) {
        System.out.println("Received login request: " + loginRequest.getEmail());
        Employee emp = employeeService.findEmployeeByEmail(loginRequest.getEmail());

        if (emp != null) {
            System.out.println("Stored password: " + emp.getPassword() );
            System.out.println("Received password: " + loginRequest.getPassword());
        }

        if (emp != null && emp.getPassword().equals(loginRequest.getPassword())) {
            return ResponseEntity.ok(emp);
        }
         
         else {
            return ResponseEntity.status(401).body("Invalid email or password");
        }
    }


}
