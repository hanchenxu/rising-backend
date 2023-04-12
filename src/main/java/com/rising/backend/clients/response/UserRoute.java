package com.rising.backend.clients.response;

import lombok.Data;

@Data
public class UserRoute  {
    private Long id;
    private Long parentId;
    private String title;
    private String path;
}
