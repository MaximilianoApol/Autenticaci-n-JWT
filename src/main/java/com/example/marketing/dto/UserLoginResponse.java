package com.example.marketing.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserLoginResponse {

	@JsonProperty("email")
	private String email;

	@JsonProperty("roles")
	private String role;

	@JsonProperty("token")
	private String token;

	@JsonProperty("expires_in")
	private Long expiresIn;
}