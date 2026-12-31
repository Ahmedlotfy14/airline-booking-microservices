package com.ahmed.mapper;

import com.ahmed.payload.dto.UserDTO;
import com.ahmed.model.User;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class UserMapper {

    private UserMapper() {}

    public static UserDTO toDto(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFullName(user.getFullName());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setLastLogin(user.getLastLogin());
        return dto;
    }

    public static List<UserDTO> toDtoList(List<User> users) {
        return users.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toList());
    }

    public static Set<UserDTO> toDtoSet(Set<User> users) {
        return users.stream()
                .map(UserMapper::toDto)
                .collect(Collectors.toSet());
    }
}
