package com.rising.backend.clients.response;

import lombok.Data;

import java.util.List;

@Data
public class RoleRoute {
    private Long id;
    private Long parentId;
    private String title;
    private List<RoleRoute> children;
}
