package com.example.marketing.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.security.core.GrantedAuthority;

import java.io.Serializable;

@Getter
@Setter
@Entity
@Data
@Table(name = "roles")
public class Role implements GrantedAuthority {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "role_id")
	@JsonProperty("role_id")
	private Integer roleId;

	@Column(name = "role_name", nullable = false, unique = true, length = 50)
	@JsonProperty("role_name")
	private String roleName;

	// 🔥 ESTE MÉTODO ES OBLIGATORIO
	@Override
	public String getAuthority() {
		return roleName;   // Spring Security usa esto como autoridad interna
	}
}
