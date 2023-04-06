package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.UserDTO;
import com.rising.backend.clients.enums.RisingSecretKey;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.mappers.UserMapper;
import com.rising.backend.services.UserService;
import com.rising.backend.utils.UserTokenDES;
import org.apache.catalina.User;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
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
        return R.ok();
    }

    @Override
    public R userLogin(UserLoginRequest userLoginRequest) throws Exception {
        String username = userLoginRequest.getUsername();
        String password = userLoginRequest.getPassword();
        QueryWrapper<UserDTO> wrapper = new QueryWrapper<>();
        wrapper.eq("username",username);
        wrapper.eq("password",password);
        wrapper.eq("user_state",1);
        List<UserDTO> users = userMapper.selectList(wrapper);
        if(users.size() == 0){
            return R.error().message("账号密码错误！");
        }
        UserTokenDES userTokenDES = new UserTokenDES();

        long expirationTime = System.currentTimeMillis() + 60 * 60 * 1000;
        String userToken = userTokenDES.encrypt(RisingSecretKey.SECRET_KEY  +  "-" + users.get(0).getId() + "-" + expirationTime);
        return R.ok().data("token",userToken);
    }

    @Override
    public R queryCurrentUser(Map<String, String> userToken) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String[] tokenArr = userTokenDES.decrypt(userToken.get("token")).split("-");
        Integer userId = Integer.valueOf(tokenArr[1]);
        UserDTO userDTO = userMapper.selectById(userId);
        CurrentUser currentUser = new CurrentUser();
        BeanUtils.copyProperties(userDTO,currentUser);
        return R.ok().data("currentUser",currentUser);
    }

    @Override
    public R registerUser() {
        UserDTO userDTO = new UserDTO();
        userDTO.setUsername("admin");
        userDTO.setPassword("1234");
        userDTO.setNickname("hancx");
        userMapper.insert(userDTO);
        return R.ok();
    }

    @Override
    public R queryUserList(int currentPage, int pageSize) {
        Page<UserDTO> page = new Page<>(currentPage,pageSize);
        QueryWrapper<UserDTO> wrapper = new QueryWrapper<>();
        wrapper.eq("user_state",1);
        Page<UserDTO> users = userMapper.selectPage(page,wrapper);
        return R.ok().data("users",users.getRecords()).data("total",users.getTotal());
    }


}
