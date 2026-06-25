package com.example.recipes.recipe_functionality.recipe.dto;

import java.util.List;

public record RecipeResponse(
        Long id,
        String name,
        String instructions,
        List<String> categories,
        Double rating
) {
}
