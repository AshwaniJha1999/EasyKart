package com.easykart.controller;

import com.easykart.entity.Cart;
import com.easykart.entity.User;
import com.easykart.service.CartService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Controller
public class CartController {

    @Autowired
    private CartService cartService;

    @GetMapping("cart/add/{id}")
    public String addToCart(@PathVariable Long id, HttpSession session){
          User user=(User)session.getAttribute("loggedInUser");

        if(user == null){
            return "redirect:/login";
        }

          cartService.addProduct(id,user);
          return "redirect:/products";
    }
    @GetMapping("/cart")
    public String openCart(HttpSession session, Model model){
         User user=(User)session.getAttribute("loggedInUser");
         List<Cart> cartItems=cartService.getCartItems(user);
         model.addAttribute("cartItems",cartItems);
         return "cart";
    }
}
