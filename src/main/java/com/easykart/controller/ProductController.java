package com.easykart.controller;

import com.easykart.entity.Category;
import com.easykart.entity.Product;
import com.easykart.service.CategoryService;
import com.easykart.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class ProductController {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ProductService productService;

    @GetMapping("/product/add")
    public String openProductForm(Model model){

        model.addAttribute("categories",categoryService.getAllCategory());
        return "add-product";
    }

    @PostMapping("/product/save")
    public String saveProduct(Product product, @RequestParam Long categoryId) {

              productService.saveProduct(product,categoryId);
              return "redirect:/product/add";
     }

     @GetMapping("/products")
     public String showProducts(Model model){

        model.addAttribute("products",productService.getAllProducts());
        return "all-products";
     }

     @GetMapping("/product/category/{id}")
     public String showProductsByCategory(@PathVariable Long id,Model model){

        List<Product> products=productService.getProductByCategory(id);
        model.addAttribute("products",products);
        return "all-products";
     }
     @GetMapping("/product/{id}")
     public String getProductById(@PathVariable Long id,Model model){
        Product product=productService.getProductById(id);
        model.addAttribute("product",product);
        return "product-details";
     }
}
