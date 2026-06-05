package com.easykart.service;


import com.easykart.entity.Seller;
import com.easykart.entity.User;
import com.easykart.repository.SellerRepository;
import com.easykart.repository.UserRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SellerService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private SellerRepository sellerRepository;

    public void becomeSeller(Seller seller, HttpSession session){
        User user=(User)session.getAttribute("loggedInUser");
        seller.setUser(user);
        sellerRepository.save(seller);
        user.setRole("SELLER");
        userRepository.save(user);

        session.setAttribute("loggedInUser",user);

    }
}
