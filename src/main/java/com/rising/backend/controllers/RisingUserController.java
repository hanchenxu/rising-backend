package com.rising.backend.controllers;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.rising.backend.clients.dto.RisingUserDAO;
import com.rising.backend.clients.request.QueryUsersReq;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.services.RisingUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Api(tags = "用户管理")
@RestController
@RequestMapping(value = "/backend/user")
@CrossOrigin
public class RisingUserController {

    @Autowired
    private RisingUserService risingUserService;
    @ApiOperation("校验token")
    @PostMapping("/checkToken")
    public R checkToken(@RequestBody Map<String,String> userToken) throws Exception {
        return risingUserService.checkToken(userToken);
    }
    @ApiOperation("用户登录")
    @PostMapping("/login")
    public R userLogin(@RequestBody UserLoginRequest userLoginRequest) throws Exception {
        return risingUserService.userLogin(userLoginRequest);
    }
    @ApiOperation("查询当前登录用户信息")
    @PostMapping("/queryCurrentUser")
    public R queryCurrentUser(@RequestBody Map<String,String> userToken) throws Exception {
        return risingUserService.queryCurrentUser(userToken);
    }
    @ApiOperation("注册用户")
    @PostMapping("/registerUser")
    public R registerUser(@RequestBody RisingUserDAO risingUserDAO) throws Exception {
        return risingUserService.registerUser(risingUserDAO);
    }
    @ApiOperation("分页查询用户列表")
    @PostMapping("/queryUserList")
    public R queryUserList(@RequestBody QueryUsersReq queryUsersReq){
        return risingUserService.queryUserList(queryUsersReq);
    }

    @ApiOperation("更新用户基本信息")
    @PostMapping("/updateUser")
    public R updateUser(@RequestBody CurrentUser user){
        return risingUserService.updateUser(user);
    }

    @ApiOperation("更新用户角色")
    @GetMapping("updateUserRoleAndState/{userId}/{roleId}/{userState}")
    public R updateUserRoleAndState(@PathVariable Integer userId,@PathVariable Integer roleId,@PathVariable Integer userState){
        RisingUserDAO userDAO = risingUserService.getById(userId);
        userDAO.setUserState(userState);
        userDAO.setRoleId(roleId);
        risingUserService.updateById(userDAO);
        return R.ok();
    }
}
