package com.easykart.controller;

import com.easykart.entity.Category;
import com.easykart.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/category/add")
    public String openCategoryForm(){
        return "add-category";
    }
    @PostMapping("/category/save")
    public String saveCategory(Category category){
        categoryService.addCategory(category);

        return "redirect:/category/add";
    }
}
