package com.example.ss14bai1.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class JwtResponse {
    private String accessToken;
    private String type = "Bearer";
    private String username;

    public JwtResponse(String accessToken, String username) {
        this.accessToken = accessToken;
        this.username = username;
        this.type = "Bearer";
    }
}