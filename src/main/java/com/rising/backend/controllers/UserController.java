package com.rising.backend.controllers;

import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.R;
import com.rising.backend.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/backend/user")
@CrossOrigin
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/checkToken")
    public R checkToken(@RequestBody Map<String,String> userToken) throws Exception {
        return userService.checkToken(userToken);
    }

    @PostMapping("/login")
    public R userLogin(@RequestBody UserLoginRequest userLoginRequest) throws Exception {
        return userService.userLogin(userLoginRequest);
    }

    @PostMapping("/queryCurrentUser")
    public R queryCurrentUser(@RequestBody Map<String,String> userToken) throws Exception {
        return userService.queryCurrentUser(userToken);
    }

    @GetMapping("/registerUser")
    public R registerUser()  {
        return userService.registerUser();
    }
}
