package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.UserDTO;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.mappers.UserMapper;
import com.rising.backend.services.UserService;
import com.rising.backend.utils.UserTokenOperate;
import com.rising.backend.utils.UserTokenDES;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,UserDTO> implements UserService {

    @Autowired
    private UserMapper userMapper;
    @Override
    public R checkToken(Map<String, String> userToken) throws Exception {
        return new UserTokenOperate().checkToken(userToken.get("token"));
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
            return R.error().message("账号或密码错误！");
        }
        return R.ok().data("token",new UserTokenOperate().createToken(users.get(0).getId().toString()));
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
