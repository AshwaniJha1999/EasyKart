package com.easykart.service;

import com.easykart.entity.Category;
import com.easykart.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public List<Category> getAllCategory(){
        List<Category> categories=categoryRepository.findAll();
        return categories;
    }
}
