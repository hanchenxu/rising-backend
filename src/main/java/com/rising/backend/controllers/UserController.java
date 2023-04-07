package com.rising.backend.controllers;

import com.rising.backend.clients.dto.UserDTO;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.R;
import com.rising.backend.services.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Api(tags = "用户管理")
@RestController
@RequestMapping(value = "/backend/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;
    @ApiOperation("校验token")
    @PostMapping("/checkToken")
    public R checkToken(@RequestBody Map<String,String> userToken) throws Exception {
        return userService.checkToken(userToken);
    }
    @ApiOperation("用户登录")
    @PostMapping("/login")
    public R userLogin(@RequestBody UserLoginRequest userLoginRequest) throws Exception {
        return userService.userLogin(userLoginRequest);
    }
    @ApiOperation("查询当前登录用户信息")
    @PostMapping("/queryCurrentUser")
    public R queryCurrentUser(@RequestBody Map<String,String> userToken) throws Exception {
        return userService.queryCurrentUser(userToken);
    }
    @ApiOperation("注册用户")
    @PostMapping("/registerUser")
    public R registerUser(@RequestBody UserDTO userDTO) throws Exception {
        return userService.registerUser(userDTO);
    }
    @ApiOperation("分页查询用户列表")
    @PostMapping("/queryUserList")
    public R queryUserList(){
        return userService.queryUserList(1,1);
    }
}
