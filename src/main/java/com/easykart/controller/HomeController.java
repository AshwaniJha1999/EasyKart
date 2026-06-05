package com.easykart.controller;

import com.easykart.entity.User;
import com.easykart.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @Autowired
    private CategoryService categoryService;


    @GetMapping("/")
    public String open(HttpSession session, Model model){

        User user =(User)session.getAttribute("loggedInUser");
        model.addAttribute("user",user);

        model.addAttribute("categories",categoryService.getAllCategory());
        return"home";
    }



}
