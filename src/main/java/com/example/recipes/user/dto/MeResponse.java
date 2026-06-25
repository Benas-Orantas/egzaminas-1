package com.example.recipes.user.dto;

import com.example.recipes.user.entity.Role;


public record MeResponse(
        Long id,
        String username,
        String email,
        Role role
) {
}
