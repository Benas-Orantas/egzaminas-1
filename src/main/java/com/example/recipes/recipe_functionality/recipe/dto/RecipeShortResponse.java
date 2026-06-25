package com.example.recipes.recipe_functionality.recipe.dto;

import com.example.recipes.recipe_functionality.category.Category;

import java.util.List;

public record RecipeShortResponse(
        Long id,
        String name,
        List<String> categories,
        Double rating
) {
}
