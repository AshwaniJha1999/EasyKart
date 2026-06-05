package com.easykart.controller;

import com.easykart.entity.User;
import com.easykart.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String openRegisterPage(){
        return "register";
    }

    @GetMapping("/login")
    public String openLoginPage(){
        return "login";
    }
    @PostMapping("/register")
    public String registerUser(User user){

      userService.registerUser(user);
       return "redirect:/";
    }

    @PostMapping("/login")
    public String loginUser(@RequestParam String email, @RequestParam String password, HttpSession session){

        User user=userService.loginUser(email,password);
        if(user!=null){

            System.out.println("Login Success");
            System.out.println(user);


            session.setAttribute("loggedInUser",user);
            return "redirect:/";
        }
        return "redirect:/";

    }
    @GetMapping("/user-logout")
    public String logout(HttpSession session){
        session.invalidate();
        return "redirect:/";
    }

}
