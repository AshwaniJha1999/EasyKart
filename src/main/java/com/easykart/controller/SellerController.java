package com.easykart.controller;

import com.easykart.entity.Seller;
import com.easykart.service.SellerService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class SellerController {

    @Autowired
    private SellerService sellerService;


    @GetMapping("/seller/register")
    public String openBecomeSeller(){

        return "become-seller";
    }
    @PostMapping("/seller/register")
    public String saveBecomeSeller(Seller seller, HttpSession session){

        sellerService.becomeSeller(seller,session);
        return "redirect:/seller/dashboard";
    }
    @GetMapping("/seller/dashboard")
    public String openSellerDashboard(){
        return "seller-dashboard";
    }
}
