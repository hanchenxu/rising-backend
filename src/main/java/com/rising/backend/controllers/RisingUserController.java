package com.rising.backend.controllers;

import com.rising.backend.clients.dto.RisingUserDTO;
import com.rising.backend.clients.request.UserLoginRequest;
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
    public R registerUser(@RequestBody RisingUserDTO risingUserDTO) throws Exception {
        return risingUserService.registerUser(risingUserDTO);
    }
    @ApiOperation("分页查询用户列表")
    @PostMapping("/queryUserList")
    public R queryUserList(){
        return risingUserService.queryUserList(1,1);
    }
}
