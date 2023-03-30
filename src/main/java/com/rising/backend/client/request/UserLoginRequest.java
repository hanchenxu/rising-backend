package com.rising.backend.client.request;

import lombok.Data;

@Data
public class UserLoginRequest {
    private String username;
    private String password;
}
