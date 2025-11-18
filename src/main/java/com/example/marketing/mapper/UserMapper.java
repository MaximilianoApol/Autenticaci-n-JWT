package com.example.marketing.mapper;

import java.time.OffsetDateTime;
import java.util.Iterator;
import java.util.Set;

import com.example.marketing.dto.UserRequest;
import com.example.marketing.dto.UserResponse;
import com.example.marketing.model.Role;
import com.example.marketing.model.User;

public final class UserMapper {

	public static UserResponse toResponse(User user) {
		if (user == null) return null;

		Set<Role> roles = user.getAuthorities();
		Role firstElement = new Role();
		if (!roles.isEmpty()) {
			Iterator<Role> iterator = roles.iterator();
			firstElement = iterator.next();
		}

		return UserResponse.builder()
				.email(user.getEmail())
				.role(firstElement.getRoleName())
				.build();
	}

	public static User toEntity(UserRequest dto) {
		if (dto == null) return null;

		User user = User.builder()
				.email(dto.getEmail())
				.fullName(dto.getFullName())           // ← AGREGAR ESTA LÍNEA
				.password(dto.getPassword())
				.active(dto.getIsActive())             // ← AGREGAR ESTA LÍNEA
				.creationDate(OffsetDateTime.now())    // ← AGREGAR ESTA LÍNEA
				.build();
		return user;
	}

	public static void copyToEntity(UserRequest dto, User entity) {
		if (dto == null || entity == null) return;
		entity.setEmail(dto.getEmail());
		entity.setFullName(dto.getFullName());         // ← AGREGAR ESTA LÍNEA
		entity.setPassword(dto.getPassword());
		entity.setActive(dto.getIsActive());           // ← AGREGAR ESTA LÍNEA
	}
}