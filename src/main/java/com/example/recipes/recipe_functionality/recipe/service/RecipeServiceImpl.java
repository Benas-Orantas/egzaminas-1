package com.example.recipes.recipe_functionality.recipe.service;

import com.example.recipes.exception.InvalidArgumentException;
import com.example.recipes.exception.ResourceNotFoundException;
import com.example.recipes.recipe_functionality.category.Category;
import com.example.recipes.recipe_functionality.category.CategoryRepository;
import com.example.recipes.recipe_functionality.recipe.RecipeRepository;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeRequest;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeResponse;
import com.example.recipes.recipe_functionality.recipe.dto.RecipeShortResponse;
import com.example.recipes.recipe_functionality.recipe.entity.Recipe;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class RecipeServiceImpl implements RecipeService{

    private final RecipeRepository recipes;
    private final CategoryRepository categories;

    @Override
    public RecipeResponse createRecipe(RecipeRequest request) {
        return toResponse(recipes.save(toEntity(request)));
    }

    @Override
    public List<RecipeShortResponse> getRecipes() {
        return recipes.findAll().stream().map(this::toShortResponse).toList();
    }

    @Override
    public RecipeResponse getRecipeById(Long id) {
        return toResponse(recipes.findById(id).orElseThrow(() -> new ResourceNotFoundException("Recipe with id of " + id)));
    }

    @Override
    public List<RecipeShortResponse> getRecipesByCategories(List<String> categoryNames) {
        return recipes.findDistinctByCategoriesNameIn(categoryNames).stream().map(this::toShortResponse).toList();
    }

    @Override
    public List<RecipeShortResponse> filterByRating(String direction) {
        if (direction.equalsIgnoreCase("asc")) {
            return recipes.findAll().stream().map(this::toShortResponse).sorted(Comparator.comparingDouble(RecipeShortResponse::rating)).toList();
        } else {
            return recipes.findAll().stream().map(this::toShortResponse).sorted(Comparator.comparingDouble(RecipeShortResponse::rating).reversed()).toList();
        }
    }

    @Override
    public RecipeResponse editRecipe(Long id, RecipeRequest request) {
        Recipe edited = toEntity(request);
        edited.setId(id);
        return toResponse(recipes.save(edited));
    }

    @Override
    public void deleteRecipe(Long id) {
        recipes.deleteById(id);
    }

    private Double checkRating(Double rating) {
        if (rating == 0.5 || rating == 1 || rating == 1.5 || rating == 2 || rating == 2.5 || rating == 3 || rating == 3.5 || rating == 4 || rating == 4.5 || rating == 5) {
            return rating;
        } else {
            throw new InvalidArgumentException();
        }
    }

    private List<Category> stringsToCategories(List<String> names) {
        return names.stream().map(n -> categories.findByName(n).orElseThrow(() -> new ResourceNotFoundException("Category with name " + n))).toList();
    }

    private List<String> categoriesToString(List<Category> categoryes) {
        return categoryes.stream().map(Category::getName).toList();
    }

    public Recipe toEntity(RecipeRequest request) {
        return new Recipe(request.name(), request.instructions(), stringsToCategories(request.categories()) , checkRating(request.rating()));
    }

    public RecipeResponse toResponse(Recipe entity) {
        return new RecipeResponse(entity.getId(), entity.getName(), entity.getInstructions(), categoriesToString(entity.getCategories()), entity.getRating());
    }

    public RecipeShortResponse toShortResponse(Recipe entity) {
        return new RecipeShortResponse(entity.getId(), entity.getName(), categoriesToString(entity.getCategories()), entity.getRating());
    }
}
