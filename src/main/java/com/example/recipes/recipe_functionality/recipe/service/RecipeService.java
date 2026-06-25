package com.example.recipes.recipe_functionality.recipe.service;

import com.example.recipes.recipe_functionality.recipe.dto.RecipeRequest;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeResponse;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeShortResponse;

import java.util.List;

public interface RecipeService {
    RecipeResponse createRecipe(RecipeRequest request);
    List<RecipeShortResponse> getRecipes();
    RecipeResponse getRecipeById(Long id);
    List<RecipeShortResponse> getRecipesByCategories(List<String> categoryNames);
    List<RecipeShortResponse> filterByRating(String direction);
    RecipeResponse editRecipe(Long id, RecipeRequest request);
    void deleteRecipe(Long id);
}
