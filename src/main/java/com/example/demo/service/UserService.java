package com.example.demo.service;

import com.example.demo.dto.UserRegistrationDto;
import com.example.demo.entity.User;

import java.util.List;

public interface UserService {
    List<User> findAll();
    User findById(Integer id);
    User save(User user);
    void delete(Integer id);
    User registerNewUser(UserRegistrationDto registrationDto);
    User findByEmail(String email);
    User getCurrentUser();
    String encodePassword(String password);
}
