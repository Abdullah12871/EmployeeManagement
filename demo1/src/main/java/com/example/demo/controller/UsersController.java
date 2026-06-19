package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.Users;
import com.example.demo.service.UserServiceImpl;

@RestController
@RequestMapping("/users")
public class UsersController {
	
	@Autowired
	private UserServiceImpl userService;
	
	@PostMapping("/register")
	public Users registerUser(Users user) {
		return userService.register(user);
	}
}
