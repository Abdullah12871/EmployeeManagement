package com.example.demo.controller;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.LoginRequest;
import com.example.demo.model.Users;
import com.example.demo.repository.UserRepository;
import com.example.demo.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController {

	private final UserRepository userRepository;
	private PasswordEncoder passwordEncoder;
	private final JwtUtil jwtUtil;
	
	public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
		this.userRepository = userRepository;
		this.passwordEncoder = passwordEncoder;
		this.jwtUtil = jwtUtil;
	}
	
	@PostMapping("/login")
	public String login( @RequestBody LoginRequest req) {
		Users user= userRepository.findByUsername(req.getUsername())
				.orElseThrow(()-> new RuntimeException ("User not found"));
		
//		Password verification, check if the passoword entered is the same as in db
		if(!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
			throw new RuntimeException ("Invalid credentials");
		}
		
		return jwtUtil.generateToken(user.getUsername(),user.getRole());
	}
	
}
