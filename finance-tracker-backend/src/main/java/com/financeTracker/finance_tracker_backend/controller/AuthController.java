package com.financeTracker.finance_tracker_backend.controller;

import com.financeTracker.finance_tracker_backend.dto.*;
import com.financeTracker.finance_tracker_backend.model.User;
import com.financeTracker.finance_tracker_backend.repository.UserRepository;
import com.financeTracker.finance_tracker_backend.security.JwtUtil;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/auth")
public class AuthController {
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private AuthenticationManager authenticationManager;
	
	@Autowired
	private JwtUtil jwtUtil;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request){
		if(userRepository.existsByUsername(request.getUsername())) {
			return ResponseEntity.badRequest().body("Username already taken");
		}
		
		User user = new User();
		user.setUsername(request.getUsername());
		user.setEmail(request.getEmail());
		user.setPassword(passwordEncoder.encode(request.getPassword()));
		
		userRepository.save(user);
		
		String token=jwtUtil.generateToken(user.getUsername());
		return ResponseEntity.ok(new AuthResponse(token,user.getUsername()));
		
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request){
		authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword()));
		
		//if the credentials are wrong the above line will throws an exception automatically.
		
		String token=jwtUtil.generateToken(request.getUsername());
		return ResponseEntity.ok(new AuthResponse(token,request.getUsername()));
		
	}
	
}
