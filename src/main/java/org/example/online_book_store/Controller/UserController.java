package org.example.online_book_store.Controller;

import org.example.online_book_store.DTO.Request.UserRequest;
import org.example.online_book_store.DTO.Response.UserREsponse;
import org.example.online_book_store.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<UserREsponse> registerUser(@RequestBody UserRequest userRequest) {
        return ResponseEntity.ok(userService.registerUser(userRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserREsponse> getUserById(@PathVariable Long id) {
        return ResponseEntity.ok(userService.getUserById(id));
    }

    @GetMapping
    public ResponseEntity<List<UserREsponse>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }
}
