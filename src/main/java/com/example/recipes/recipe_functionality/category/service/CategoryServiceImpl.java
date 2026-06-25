package com.example.recipes.recipe_functionality.category.service;

import com.example.recipes.exception.ResourceNotFoundException;
import com.example.recipes.recipe_functionality.category.Category;
import com.example.recipes.recipe_functionality.category.CategoryRepository;
import com.example.recipes.recipe_functionality.category.dto.CategoryRequest;
import com.example.recipes.recipe_functionality.category.dto.CategoryResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService{

    private final CategoryRepository categories;

    @Override
    public List<String> getCategoryNames() {
        return categories.findAll().stream().map(Category::getName).toList();
    }

    @Override
    public List<CategoryResponse> getCategories() {
        return categories.findAll().stream().map(this::toResponse).toList();
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        return toResponse(findById(id));
    }

    @Override
    public CategoryResponse createCategory(CategoryRequest request) {
        return toResponse(categories.save(toEntity(request)));
    }

    @Override
    public CategoryResponse editCategory(Long id, CategoryRequest request) {
        Category category = findById(id);
        category.setName(request.name());
        category.setDescription(request.description());
        return toResponse(categories.save(category));
    }

    @Override
    public void deleteCategory(Long id) {
        categories.deleteById(id);
    }

    private Category findById(Long id) {
        return categories.findById(id).orElseThrow(() -> new ResourceNotFoundException("Category with id of " + id));
    }

    public Category toEntity(CategoryRequest request) {
        return new Category(request.name(), request.description());
    }

    public CategoryResponse toResponse(Category entity) {
        return new CategoryResponse(entity.getId(), entity.getName(), entity.getDescription());
    }
}
