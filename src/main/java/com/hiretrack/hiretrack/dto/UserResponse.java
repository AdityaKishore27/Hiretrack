package com.hiretrack.hiretrack.dto;

import com.hiretrack.hiretrack.enums.UserRole;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private UserRole role;
}