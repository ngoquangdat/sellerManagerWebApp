package com.example.sellermanager.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.sellermanager.entity.User;
import com.example.sellermanager.repository.UserRepository;

@Service
public class UserService {


    @Autowired
    private UserRepository repo;

    public boolean login(String username, String password) {
        return repo.findByUsernameAndPassword(username, password).isPresent();
    }

    public boolean register(User user) {
        if (repo.findByUsername(user.getUsername()).isPresent()) {
            return false;
        }
        repo.save(user);
        return true;
    }
}

