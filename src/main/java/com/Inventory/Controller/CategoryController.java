package com.Inventory.Controller;
import com.Inventory.Demo.Category;
import com.Inventory.Response.InventoryResponse;
import com.Inventory.Service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")

public class CategoryController {
    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }
    CategoryService categoryService;

    @GetMapping("/{categoryId}")
    public ResponseEntity<Object> findByCategory(@PathVariable ("categoryId") Long categoryId)
    {
        return InventoryResponse.responseEntity("Request category Details are give here",
                HttpStatus.OK,categoryService.findByCategory(categoryId));
    }
    @GetMapping
    public List<Category>findAllCategory()
    {
        return categoryService.findAllCategory();
    }
    @PostMapping
    public Category addCategory(@RequestBody Category category)
    {
        return categoryService.addCategory(category);
    }
    @PutMapping
    public Category updateCategory(@RequestBody Category category)
    {
        return categoryService.updateCategory(category);
    }
    @DeleteMapping("/{categoryId}")
    public String deleteCategory(@PathVariable ("categoryId") Long categoryId)
    {
        categoryService.deleteCategory(categoryId);
        return "success";
    }
}
