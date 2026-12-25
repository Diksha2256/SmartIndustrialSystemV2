package com.smartindustrial.backend.dto;

import com.smartindustrial.backend.entity.Role;

public record UserResponse(Long id, String name, String email, Role role) {
}