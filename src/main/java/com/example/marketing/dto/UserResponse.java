package com.example.marketing.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {

	@JsonProperty("email")
	private String email;

	// For detail endpoints - include role names
	@JsonProperty("roles")
	private String role;
}