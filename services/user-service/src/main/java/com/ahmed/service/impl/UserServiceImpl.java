package com.ahmed.service.impl;


import com.ahmed.mapper.UserMapper;
import com.ahmed.model.User;
import com.ahmed.payload.dto.UserDTO;
import com.ahmed.repository.UserRepository;
import com.ahmed.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    @Override
    public UserDTO getUserByEmail(String email) throws Exception {
        User user = userRepository.findByEmail(email);
        if(user == null){
            throw new Exception("user not found");
        }
        return UserMapper.toDto(user);
    }

    @Override
    public UserDTO getUserById(long id) throws Exception {

        User user = userRepository.findById(id).orElseThrow(
                () -> new Exception("user not found")
        );
        return UserMapper.toDto(user);
    }

    @Override
    public List<UserDTO> getAllUsers() {
        return userRepository.findAll().stream().map(UserMapper::toDto).toList();
    }
}
