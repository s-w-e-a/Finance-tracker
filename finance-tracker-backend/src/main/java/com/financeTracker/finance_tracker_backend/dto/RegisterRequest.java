package com.financeTracker.finance_tracker_backend.dto;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;

@Data
public class RegisterRequest {
	@NotBlank(message="Username is required.")
	private String username;
	
	@NotBlank(message="Email is required.")
	@Email(message="Email should be valid.")
	private String email;
	
	@NotBlank(message="Password is required.")
	private String password;
}
