package org.example.online_book_store.Service.Impl;

import org.example.online_book_store.DTO.Request.UserRequest;
import org.example.online_book_store.DTO.Response.UserREsponse;
import org.example.online_book_store.Exception.UserException;
import org.example.online_book_store.Mapper.UserMapper;
import org.example.online_book_store.Repository.UserRepository;
import org.example.online_book_store.Service.UserService;
import org.example.online_book_store.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserREsponse registerUser(UserRequest userRequest) {
        if (userRepository.existsByUsername(userRequest.getUsername())) {
            throw new UserException("Username is already taken!");
        }
        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new UserException("Email is already in use!");
        }

        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setEmail(userRequest.getEmail());
        user.setPasswordHash(userRequest.getPassword()); // In a real app, encode this password
        user.setFullName(userRequest.getFullName());
        user.setRoles(userRequest.getRoles());

        User savedUser = userRepository.save(user);
        return userMapper.toResponse(savedUser);
    }

    @Override
    public UserREsponse getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserException("User not found with id: " + id));
        return userMapper.toResponse(user);
    }

    @Override
    public List<UserREsponse> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toResponse)
                .collect(Collectors.toList());
    }
}
