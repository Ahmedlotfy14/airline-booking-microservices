package com.ahmed.payload.dto;

import com.ahmed.enums.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Builder
public class UserDTO {
    private long id;
    private String email;
    private String password;
    private String fullName;
    private UserRole role;
    private String phone;
    private LocalDateTime lastLogin;
    private LocalDateTime updatedAt;
}
