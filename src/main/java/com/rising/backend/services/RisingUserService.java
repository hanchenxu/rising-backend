package com.rising.backend.services;

import com.baomidou.mybatisplus.extension.service.IService;
import com.rising.backend.clients.dto.RisingUserDTO;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.R;

import java.util.Map;

public interface RisingUserService extends IService<RisingUserDTO> {
    R checkToken(Map<String,String> userToken) throws Exception;
    R userLogin(UserLoginRequest userLoginRequest) throws Exception;
    R queryCurrentUser(Map<String,String> userToken) throws Exception;
    R registerUser(RisingUserDTO risingUserDTO) throws Exception;
    R queryUserList(int currentPage,int pageSize);
}
