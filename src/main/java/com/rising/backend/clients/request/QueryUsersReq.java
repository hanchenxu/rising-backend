package com.rising.backend.clients.request;

import lombok.Data;

@Data
public class QueryUsersReq extends BasicRequest {
    public String username;
    public String nickname;
    public Integer roleId;
    public Integer userState;
}
