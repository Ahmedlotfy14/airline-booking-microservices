package com.ahmed.service;


import com.ahmed.model.User;
import com.ahmed.payload.dto.UserDTO;

import java.util.List;

public interface UserService {

    UserDTO getUserByEmail(String email) throws Exception;
    UserDTO getUserById(long id) throws Exception;
    List<UserDTO> getAllUsers();

  }
