package com.example.springboot.util;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}
