package com.example.marketing.model;

import java.time.OffsetDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import javax.management.relation.Role;

@Getter
@Setter
@Entity
@Table(name = "authors")
public class Author  {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "author_api_id")
    private Integer authorId;

    @Column(name = "username", nullable = false, unique = true)
    private String username;

    @Column(name = "is_verified", nullable = false)
    private Boolean isVerified = false;

    @Column(name = "follower_count")
    private Integer followerCount = 0;

    @Column(name = "is_priority_influencer", nullable = false)
    private Boolean isPriorityInfluencer = false;

    @Column(name = "first_registration_date", nullable = false)
    private OffsetDateTime firstRegistrationDate = OffsetDateTime.now();

}