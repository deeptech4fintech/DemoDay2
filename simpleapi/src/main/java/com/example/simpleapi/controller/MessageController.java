package com.example.simpleapi.controller;



import com.example.simpleapi.model.Message.Employee;
import com.example.simpleapi.model.Message.Student;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class MessageController {

    private List<Student> students = new ArrayList<>();
    private List<Employee> employees = new ArrayList<>();
    
 
    @PostMapping("/poststudent")
    public Student addMessage(@RequestBody Student message) {
        students.add(message);
        return message;
    }

    @GetMapping("/getallstudents")
    public List<Student> getMessages() {
        return students;
    }
    @PostMapping("/postemployee")
    public Employee addEmployee(@RequestBody Employee employee) {
        employees.add(employee);
        return employee;
    }

    @GetMapping("/allemployees")
    public List<Employee> getEmployees() {
        return employees;
    }
    
    
    
    
    
}
