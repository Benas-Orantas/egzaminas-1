package com.example.recipes.recipe_functionality.category.service;

import com.example.recipes.recipe_functionality.category.dto.CategoryRequest;
import com.example.recipes.recipe_functionality.category.dto.CategoryResponse;

import java.util.List;

public interface CategoryService {
    List<String> getCategoryNames();
    List<CategoryResponse> getCategories();
    CategoryResponse getCategoryById(Long id);
    CategoryResponse createCategory(CategoryRequest request);
    CategoryResponse editCategory(Long id, CategoryRequest request);
    void deleteCategory(Long id);
}
