package com.example.marketing.model;

import jakarta.persistence.*;
import lombok.*;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.OffsetDateTime;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
@Table(name = "users")
public class User implements UserDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "user_id")
	@JsonProperty("user_id")
	private Integer userId;

	@Column(name = "full_name", nullable = false, length = 100)
	@JsonProperty("full_name")
	private String fullName;

	@Column(name = "email", nullable = false, unique = true, length = 100)
	@JsonProperty("email")
	private String email;

	@Column(name = "password_hash", nullable = false , length = 255)
	@JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
	private String password;

	@Column(name = "is_active", nullable = false)
	@JsonProperty("is_active")
	private Boolean active = true;

	@Column(name = "creation_date", nullable = false)
	@JsonProperty("creation_date")
	private OffsetDateTime creationDate = OffsetDateTime.now();

	// 🔥 Relación directa User -> Role (Many-to-Many)
	@ManyToMany(fetch = FetchType.EAGER)
	@JoinTable(name = "user_roles", joinColumns = @JoinColumn(name = "user_id"), inverseJoinColumns = @JoinColumn(name = "role_id"))
	private Set<Role> authorities;


	@Override
	public String getUsername() {
		return getEmail();
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}
}
