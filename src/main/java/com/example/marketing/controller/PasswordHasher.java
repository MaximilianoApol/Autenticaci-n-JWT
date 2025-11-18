package com.example.marketing.controller;


import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordHasher {
	public static void main(String[] args) {
		BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

		// Hashea todas las contraseñas que necesites
		System.out.println("12345678 -> " + encoder.encode("12345678"));
		System.out.println("admin123 -> " + encoder.encode("admin123"));
		System.out.println("password -> " + encoder.encode("password"));

//		12345678 -> $2a$10$7TYUgwH8zOzVrJ3qs8ZL.e8KW9dVm/PdP6bB4Xwki44K2.qTcrsVq
//		admin123 -> $2a$10$O9kJ82kEeeEEuVoxB/mp2eWoqxJlj9kD3YiNzMdyth129LD8c6VjW
//		password -> $2a$10$lCE/Od2lWkVpnIdXmQK7MOZdCPLFTotbe6fmHhv1ur.ZFoAfKRoxy
	}
}