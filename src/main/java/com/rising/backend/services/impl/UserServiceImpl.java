package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.UserDTO;
import com.rising.backend.clients.enums.RisingSecretKey;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.mappers.UserMapper;
import com.rising.backend.services.UserService;
import com.rising.backend.utils.UserTokenDES;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

import static java.lang.Long.parseLong;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,UserDTO> implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Override
    public R checkToken(Map<String, String> userToken) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String[] tokenArr;
        try {
            String tokenInfo = userTokenDES.decrypt(userToken.get("token"));
            tokenArr = tokenInfo.split("-");
            if (tokenArr.length != 3 || !Objects.equals(tokenArr[0], RisingSecretKey.SECRET_KEY)) {
                return R.error().message("token非法格式错误！");
            } else if (System.currentTimeMillis() > parseLong(tokenArr[2])) {
                return R.error().message("登录过期，请重新登录！");
            }
        } catch (Exception e) {
            return R.error().message("token非法格式错误！");
        }
        return R.ok().data("username", tokenArr[1]);
    }

    @Override
    public R userLogin(UserLoginRequest userLoginRequest) throws Exception {
        String username = userLoginRequest.getUsername();
        String password = userLoginRequest.getPassword();
        if(!username.equals(password)){
            return R.error().message("账号密码错误！");
        }
        UserTokenDES userTokenDES = new UserTokenDES();

        long expirationTime = System.currentTimeMillis() + 60 * 60 * 1000;
        String userToken = userTokenDES.encrypt(RisingSecretKey.SECRET_KEY  +  "-" + username + "-" + expirationTime);
        return R.ok().data("token",userToken);
    }

    @Override
    public R queryCurrentUser(Map<String, String> userToken) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String[] tokenArr = userTokenDES.decrypt(userToken.get("token")).split("-");
        CurrentUser user = new CurrentUser();
        user.setUsername(tokenArr[1]);
        user.setNickName("羡阳");
        user.setWorkNum("A0134");
        user.setGroupStr("质量保障部");
        user.setRoleStr("测试经理");
        user.setEntryDate("2019-10-01");
        user.setAvatar("https://zos.alipayobjects.com/rmsportal/ODTLcjxAfvqbxHnVXCYX.png");

        UserDTO userDTO = userMapper.selectById(6);
        return R.ok().data("currentUser",user).data("userDTO",userDTO);
    }
}
