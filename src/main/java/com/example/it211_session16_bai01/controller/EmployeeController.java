package com.example.it211_session16_bai01.controller;

import com.example.it211_session16_bai01.model.entity.Employee;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
    List<Employee> employees=new ArrayList<>(
            List.of(
                    new Employee(1L, "Nguyễn Việt Minh", 30000000.0),
                    new Employee(2L, "Trần Thu Hà", 25000000.0),
                    new Employee(3L, "Lê Quang Minh", 28000000.0)
            )
    );

    @GetMapping
    public List<Employee> getEmployees() {
        return  employees;
    }
}
