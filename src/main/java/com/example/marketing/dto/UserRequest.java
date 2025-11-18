package com.example.marketing.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserRequest {

	@NotBlank(message = "El email es obligatorio")
	@Email(message = "El formato del email no es válido")
	@Size(max = 100, message = "El email no puede exceder 100 caracteres")
	private String email;

	@NotBlank(message = "El nombre es obligatorio")
	private String fullName;

	@NotBlank(message = "La contraseña es obligatoria")
	@Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
	private String password;

	@NotNull(message = "Debe indicar si el usuario está activo")
	private Boolean isActive;

	private String role;
}
