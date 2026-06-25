package com.example.recipes.recipe_functionality.recipe.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record RecipeRequest(
        @NotBlank(message = "Name is required")
        String name,
        @NotBlank(message = "Instructions are required")
        String instructions,
        @NotNull(message = atLeast)
        @NotEmpty(message = atLeast)
        List<String> categories,
        Double rating

) {
    private static final String atLeast = "Recipe must have at least one category";
}
