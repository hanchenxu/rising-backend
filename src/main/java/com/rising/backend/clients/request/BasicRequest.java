package com.rising.backend.clients.request;

import lombok.Data;

@Data
public class BasicRequest {
    private Integer current;
    private Integer pageSize;
}
