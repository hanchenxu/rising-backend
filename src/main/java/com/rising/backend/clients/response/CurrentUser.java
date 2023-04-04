package com.rising.backend.clients.response;

import lombok.Data;

@Data
public class CurrentUser {
    private String username;
    private String nickName;
    private String workNum;
    private String groupStr;
    private String roleStr;
    private String entryDate;
    private String avatar;
}
