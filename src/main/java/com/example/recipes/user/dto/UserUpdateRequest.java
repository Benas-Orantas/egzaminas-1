package com.example.recipes.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        @NotBlank(message = "Your current password" + emptyOrNull)
        @Size(max = 50, message = "Your current Password" + moreThan + 50 + chara)
        String currentPassword,
        @NotBlank(message = emptyOrNull)
        @Size(max = 53, message = "Username" + moreThan + 53 + chara)
        String newUsername,
        @NotBlank(message = emptyOrNull)
        @Email(message = "Invalid email address")
        String newEmail,
        @NotBlank
        @Size(max = 50, message = "Your new Password" + moreThan + 50 + chara)
        String newPassword
) {
    private static final String emptyOrNull = " cannot not be empty or null";
    private static final String moreThan = " cannot have more than ";
    private static final String chara = " characters";
}
