package com.rising.backend.services;

import com.baomidou.mybatisplus.extension.service.IService;
import com.rising.backend.clients.dto.UserDTO;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.R;

import java.util.Map;

public interface UserService extends IService<UserDTO> {
    R checkToken(Map<String,String> userToken) throws Exception;
    R userLogin(UserLoginRequest userLoginRequest) throws Exception;
    R queryCurrentUser(Map<String,String> userToken) throws Exception;
    R registerUser(UserDTO userDTO) throws Exception;
    R queryUserList(int currentPage,int pageSize);
}
