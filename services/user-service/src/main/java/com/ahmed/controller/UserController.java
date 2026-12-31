package com.ahmed.controller;

import com.ahmed.payload.dto.UserDTO;
import com.ahmed.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class         UserController {

    private final UserService userService;

    @GetMapping("api/users/profile")
    public ResponseEntity<UserDTO> getUserByEmail(@RequestHeader("X-User-Email") String email) throws Exception
    {
        UserDTO user = userService.getUserByEmail(email);
        return ResponseEntity.ok(user);
    }


    @GetMapping("/api/users/{userId}")
    public ResponseEntity<UserDTO> getUserById(@PathVariable("userId") Long userId) throws Exception
    {
        UserDTO user = userService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping()
    public ResponseEntity<List<UserDTO>> getAllUsers() {
        List<UserDTO> users = userService.getAllUsers();
        return ResponseEntity.ok(users);
    }


}
