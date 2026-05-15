package com.wipro.security.controller;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {
@GetMapping
@PreAuthorize("hasRole('ROLE_USER') or hasRole('ROLE_ADMIN')")
public String getAllEmployees(Authentication authentication) {
	return "User: " + authentication.getName() + " | Roles" + authentication.getAuthorities() +" You received all employees list";
	
}
@PostMapping
@PreAuthorize("hasRole('ROLE_ADMIN')")
public String saveEmployees() {
	return "You saved a employee";
}
@PutMapping
@PreAuthorize("hasRole('ROLE_ADMIN')")
public String updateEmployees() {
	return"you updated a employee";
}
}
