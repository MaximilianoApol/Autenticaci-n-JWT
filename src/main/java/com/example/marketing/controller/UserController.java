package com.example.marketing.controller;

import com.example.marketing.dto.UserLoginRequest;
import com.example.marketing.dto.UserLoginResponse;
import com.example.marketing.dto.UserRequest;
import com.example.marketing.mapper.UserLoginMapper;
import com.example.marketing.model.User;
import com.example.marketing.service.JwtService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.example.marketing.dto.UserResponse;
import com.example.marketing.service.UserService;
import lombok.RequiredArgsConstructor;

import java.util.NoSuchElementException;


@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
	private final UserService service;
	private final JwtService jwtService;
	private final PasswordEncoder passwordEncoder;

	@PostMapping("/login")
	public ResponseEntity<UserLoginResponse> authenticate(@RequestBody UserLoginRequest loginRequest) {
		User authenticatedUser = service.authenticate(loginRequest);
		UserLoginResponse userLoginResponse = UserLoginMapper.toResponse(authenticatedUser);

		String jwtToken = jwtService.generateToken(authenticatedUser);
		userLoginResponse.setToken(jwtToken);
		userLoginResponse.setExpiresIn(jwtService.getExpirationTime());
		return ResponseEntity.ok(userLoginResponse);
	}

	// Registro público (solo puede crear usuarios con rol USER)
	@PostMapping("/register")
	public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest user) {
		// Forzar rol USER para registro público (ignorar lo que envíe el cliente)
		user.setRole("ROLE_USER");

		// Hashear contraseña
		user.setPassword(passwordEncoder.encode(user.getPassword()));

		try {
			UserResponse created = service.create(user);
			return ResponseEntity.status(HttpStatus.CREATED).body(created);
		} catch (NoSuchElementException e) {
			// El rol no existe en la BD
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		} catch (Exception e) {
			// Otro error (email duplicado, etc.)
			return ResponseEntity.status(HttpStatus.CONFLICT).build();
		}
	}

	// Crear usuario con cualquier rol (solo ADMIN)
	@PostMapping("/admin")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<UserResponse> createByAdmin(@RequestBody UserRequest user) {
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		UserResponse created = service.create(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(created);
	}

    /*@PostMapping("/login")
    public ResponseEntity<UserResponse> authenticate(@RequestBody UserRequest request) {
        User authenticatedUser = service.authenticate(request);
        System.out.println(authenticatedUser.getEmail());
        String jwtToken = jwtService.generateToken(authenticatedUser);
        UserResponse userResponse = UserResponse.builder().token(jwtToken).expiresIn(jwtService.getExpirationTime()).build();
        return ResponseEntity.ok(userResponse);
    }*/
}
