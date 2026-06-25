package com.example.recipes.recipe_functionality.recipe.entity;

import com.example.recipes.exception.InvalidArgumentException;
import com.example.recipes.recipe_functionality.category.Category;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Table(name = "app_recipe")
@Entity
@Getter
@Setter
@NoArgsConstructor
public class Recipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String instructions;
    private Double rating;
    @OneToMany
    private List<Category> categories;

    public Recipe(String name, String instructions, List<Category> categories, Double rating) {
        this.name = name;
        this.instructions = instructions;
        this.categories = categories;
        this.rating = rating;
    }
}
