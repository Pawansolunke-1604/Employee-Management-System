package com.ems.ems.controller;

import com.ems.ems.entity.Employee;
import com.ems.ems.service.EmployeeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.ems.ems.dto.EmployeeResponseDTO;


import java.util.List;

@Controller
public class PageController {
    private final EmployeeService employeeService;

    // Constructor Injection
    public PageController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("/login")
    public String showLoginPage(){

        return "login";

    }

    @PostMapping("/login")
    public String loginUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String role,
            Model model) {

        System.out.println(username + " " + password + " " + role);

        if(username.equals("admin@ems.com") && password.equals("admin123")) {
            return "dashboard";
        }

        model.addAttribute("error","Invalid username or password");

        return "login";
    }
    @GetMapping("/dashboard")
    public String dashboard(Model model){

        model.addAttribute("username","Admin");

        return "dashboard";
    }


    @GetMapping("/employees")
    public String employees(Model model){
        System.out.println("EMPLOYEE PAGE HIT");

        List<EmployeeResponseDTO> employees = employeeService.getAllEmployees();

        model.addAttribute("employees", employees);

        return "employees";
    }
}

