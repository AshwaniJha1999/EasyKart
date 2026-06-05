package com.easykart.service;

import com.easykart.entity.Cart;
import com.easykart.entity.Product;
import com.easykart.entity.User;
import com.easykart.repository.CartRepository;
import com.easykart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CartService {



    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private ProductRepository productRepository;

    public void addProduct(Long productId,
                           User user){
        Product product=productRepository.findById(productId).orElse(null);

        if(product==null){
            return;
        }
        Optional<Cart> existingCart=cartRepository.findByUserAndProduct(user,product);

        if(existingCart.isPresent()){
           Cart cart=existingCart.get();
             cart.setQuantity(cart.getQuantity()+1);
             cartRepository.save(cart);
        }else{
            Cart cart=new Cart();
            cart.setQuantity(1);
            cart.setUser(user);
            cart.setProduct(product);
            cartRepository.save(cart);
        }
    }
    public List<Cart> getCartItems(User user){
        return cartRepository.findByUser(user);
    }

}
