
package com.test1.Springboot_Api.service;

import com.test1.Springboot_Api.dto.RegisterRequest;
import com.test1.Springboot_Api.entity.User;
import com.test1.Springboot_Api.repository.UserRepository;
import com.test1.Springboot_Api.security.JwtService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;


    public String register(RegisterRequest request){
        // 🔥 vérification
        if(userRepository.findByEmail(request.getEmail()).isPresent()){
            throw new RuntimeException("Email déjà utilisé");
        }
        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepository.save(user);

        return jwtService.generateToken(user.getEmail());
    }
    public String login(String email, String password){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if(!passwordEncoder.matches(password, user.getPassword())){
            throw new RuntimeException("Invalid password");
        }

        return jwtService.generateToken(user.getEmail());
    }

}