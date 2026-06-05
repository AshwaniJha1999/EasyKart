package com.easykart.service;

import com.easykart.entity.Category;
import com.easykart.entity.Product;
import com.easykart.repository.CategoryRepository;
import com.easykart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public void saveProduct(Product product,Long categoryId){

      Category category =  categoryRepository.findById(categoryId).orElse(null);
       if(category==null){
           throw new RuntimeException("Category Not Found");

       }
       product.setCategory(category);

        productRepository.save(product);

    }

    public List<Product> getAllProducts(){
       List<Product> products= productRepository.findAll();
       return products;
    }

    public List<Product> getProductByCategory(Long categoryId){

        return productRepository.findByCategoryId(categoryId);
    }
    public Product getProductById(Long id){

        return productRepository.findById(id).orElse(null);

    }
}
