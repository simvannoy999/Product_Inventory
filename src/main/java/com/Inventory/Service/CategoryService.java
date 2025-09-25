package com.Inventory.Service;

import com.Inventory.Demo.Category;

import java.util.List;

public interface CategoryService {

    public Category findByCategory(Long categoryId);
    public List<Category>findAllCategory();
    public Category addCategory(Category category);
    public Category updateCategory(Category category);
    public String deleteCategory(Long categoryId);
}
