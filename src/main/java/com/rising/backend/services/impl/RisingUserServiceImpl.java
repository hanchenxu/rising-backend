package com.rising.backend.services.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rising.backend.clients.dto.RisingUserDTO;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.mappers.RisingUserMapper;
import com.rising.backend.services.RisingUserService;
import com.rising.backend.utils.UserTokenOperate;
import com.rising.backend.utils.UserTokenDES;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class RisingUserServiceImpl extends ServiceImpl<RisingUserMapper, RisingUserDTO> implements RisingUserService {

    @Autowired
    private RisingUserMapper risingUserMapper;
    @Override
    public R checkToken(Map<String, String> userToken) throws Exception {
        return new UserTokenOperate().checkToken(userToken.get("token"));
    }

    @Override
    public R userLogin(UserLoginRequest userLoginRequest) throws Exception {
        String username = userLoginRequest.getUsername();
        String password = userLoginRequest.getPassword();
        QueryWrapper<RisingUserDTO> wrapper = new QueryWrapper<>();
        wrapper.eq("username",username);
        wrapper.eq("password",password);
        wrapper.eq("user_state",1);
        List<RisingUserDTO> users = risingUserMapper.selectList(wrapper);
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
        RisingUserDTO risingUserDTO = risingUserMapper.selectById(userId);
        CurrentUser currentUser = new CurrentUser();
        BeanUtils.copyProperties(risingUserDTO,currentUser);
        return R.ok().data("currentUser",currentUser);
    }

    @Override
    public R registerUser(RisingUserDTO risingUserDTO) {
        risingUserDTO.setRoleId(1);
        risingUserMapper.insert(risingUserDTO);
        return R.ok();
    }

    @Override
    public R queryUserList(int currentPage, int pageSize) {
        Page<RisingUserDTO> page = new Page<>(currentPage,pageSize);
        QueryWrapper<RisingUserDTO> wrapper = new QueryWrapper<>();
        wrapper.eq("user_state",1);
        Page<RisingUserDTO> users = risingUserMapper.selectPage(page,wrapper);
        return R.ok().data("users",users.getRecords()).data("total",users.getTotal());
    }
}
