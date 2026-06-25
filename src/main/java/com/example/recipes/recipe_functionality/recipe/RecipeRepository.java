package com.example.recipes.recipe_functionality.recipe;

import com.example.recipes.recipe_functionality.recipe.entity.Recipe;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {
    List<Recipe> findDistinctByCategoriesNameIn(List<String> categoryNames);
}
