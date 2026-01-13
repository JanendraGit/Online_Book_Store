package org.example.online_book_store.Mapper;

import org.example.online_book_store.DTO.Response.UserREsponse;
import org.example.online_book_store.DTO.UserDTO;
import org.example.online_book_store.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserDTO toDTO(User user) {
        if (user == null) return null;
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setRoles(user.getRoles());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }

    public UserREsponse toResponse(User user) {
        if (user == null) return null;
        UserREsponse response = new UserREsponse();
        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEmail(user.getEmail());
        response.setFullName(user.getFullName());
        response.setRoles(user.getRoles());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
}
