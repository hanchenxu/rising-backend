package com.rising.backend.clients.request;

import lombok.Data;

@Data
public class QueryRoutesRequest extends BasicRequest{
    private String title;
    private String path;
    private Integer isMenu;
    private Integer routeState;
}
