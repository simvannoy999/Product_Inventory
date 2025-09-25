package com.Inventory.Service.Implement;

import com.Inventory.Demo.Category;
import com.Inventory.Exception.InventoryExceptionNotFound;
import com.Inventory.Repository.CategoryRepository;
import com.Inventory.Service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryImplement implements CategoryService {

    public CategoryImplement(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }
    CategoryRepository categoryRepository;

    @Override
    public Category findByCategory(Long categoryId) {
        if (categoryRepository.findById(categoryId).isEmpty())
        {
            throw new InventoryExceptionNotFound("No Category is ID : " + categoryId );
        }
        return categoryRepository.findById(categoryId).get();
    }
    @Override
    public List<Category> findAllCategory() {
        return categoryRepository.findAll();
    }
    @Override
    public Category addCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Category category) {
        return categoryRepository.save(category);
    }

    @Override
    public String deleteCategory(Long categoryId) {
        categoryRepository.deleteById(categoryId);
        return "success";
    }
}
