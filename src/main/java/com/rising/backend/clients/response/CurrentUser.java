package com.rising.backend.clients.response;

import lombok.Data;

@Data
public class CurrentUser {
    private Long id;
    private String username;
    private String nickname;
    private String avatar;
    private Integer roleId;
    private String roleName;
}
