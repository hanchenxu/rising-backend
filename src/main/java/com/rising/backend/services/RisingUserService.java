package com.rising.backend.services;

import com.baomidou.mybatisplus.extension.service.IService;
import com.github.yulichang.base.MPJBaseService;
import com.rising.backend.clients.dto.RisingUserDAO;
import com.rising.backend.clients.request.QueryUsersReq;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;

import java.util.Map;

public interface RisingUserService extends MPJBaseService<RisingUserDAO> {
    R checkToken(Map<String,String> userToken) throws Exception;
    R userLogin(UserLoginRequest userLoginRequest) throws Exception;
    R queryCurrentUser(Map<String,String> userToken) throws Exception;
    R registerUser(RisingUserDAO risingUserDAO) throws Exception;
    R queryUserList(QueryUsersReq queryUsersReq);

    R updateUser(CurrentUser user);
}
