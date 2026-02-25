package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;

public interface UserService {
    User login(String account, String password);

    User register(User user, String confirmPassword);

    void saveUser(UserDto dto);
}