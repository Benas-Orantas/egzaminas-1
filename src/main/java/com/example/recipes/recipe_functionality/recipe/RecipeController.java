package com.example.recipes.recipe_functionality.recipe;

import com.example.recipes.recipe_functionality.recipe.dto.RecipeRequest;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeResponse;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeShortResponse;
import com.example.recipes.recipe_functionality.recipe.service.RecipeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/app/recipes")
@RequiredArgsConstructor
@Valid
@Validated
public class RecipeController {
    private final RecipeService recipes;

    @PostMapping("/post")
    public ResponseEntity<RecipeResponse> postRecipe(@RequestBody RecipeRequest request) {
        return ResponseEntity.ok(recipes.createRecipe(request));
    }

    @GetMapping
    public ResponseEntity<List<RecipeShortResponse>> getRecipes() {
        return ResponseEntity.ok(recipes.getRecipes());
    }

    @GetMapping("/recipe/{id}")
    public ResponseEntity<RecipeResponse> getRecipeById(@PathVariable Long id) {
        return ResponseEntity.ok(recipes.getRecipeById(id));
    }

    @GetMapping("/category")
    public ResponseEntity<List<RecipeShortResponse>> getRecipesByCategories(@RequestBody List<String> categories) {
        return ResponseEntity.ok(recipes.getRecipesByCategories(categories));
    }

    @GetMapping("/ratings")
    public ResponseEntity<List<RecipeShortResponse>> filterRecipesByRating(@RequestBody String direction) {
        return ResponseEntity.ok(recipes.filterByRating(direction));
    }

    @PutMapping("/edit/{id}")
    public ResponseEntity<RecipeResponse> updateRecipe(@PathVariable Long id, @RequestBody RecipeRequest request) {
        return ResponseEntity.ok(recipes.editRecipe(id, request));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteRecipe(@PathVariable Long id) {
        recipes.deleteRecipe(id);
        return ResponseEntity.noContent().build();
    }
}
