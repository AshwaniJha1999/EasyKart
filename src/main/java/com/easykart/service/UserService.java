package com.easykart.service;


import com.easykart.entity.User;
import com.easykart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    public String registerUser(User user){

        User existingUser=userRepository.findByEmail(user.getEmail());

        if(existingUser!=null){
            return "Email already Registered";
        }

        user.setRole("BUYER");

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        userRepository.save(user);

        return "Registration Successful";

    }

    public User loginUser(String email,String password){
        User user=userRepository.findByEmail(email);

        if(user!=null && passwordEncoder.matches(password,user.getPassword())){
                return user;
        }
        return null;
    }

}
