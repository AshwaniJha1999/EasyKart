package com.easykart.repository;

import com.easykart.entity.Cart;
import com.easykart.entity.Product;
import com.easykart.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartRepository extends JpaRepository<Cart,Long> {
    Optional<Cart> findByUserAndProduct(User user, Product product);
    List<Cart> findByUser(User user);
}
