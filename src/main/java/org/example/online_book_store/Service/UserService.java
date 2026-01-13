package org.example.online_book_store.Service;

import org.example.online_book_store.DTO.Request.UserRequest;
import org.example.online_book_store.DTO.Response.UserREsponse;

import java.util.List;

public interface UserService {
    UserREsponse registerUser(UserRequest userRequest);
    UserREsponse getUserById(Long id);
    List<UserREsponse> getAllUsers();
}
