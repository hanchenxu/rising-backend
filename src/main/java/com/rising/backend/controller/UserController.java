package com.rising.backend.controller;

import com.rising.backend.client.enums.RisingSecretKey;
import com.rising.backend.client.request.UserLoginRequest;
import com.rising.backend.client.response.R;
import com.rising.backend.utils.UserTokenDES;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.Map;
import java.util.Objects;

import static java.lang.Long.parseLong;

@RestController
@RequestMapping(value = "/backend/user")
@CrossOrigin
public class UserController {

    @PostMapping("/checkToken")
    public R checkToken(@RequestBody Map<String,String> userToken) throws Exception {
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

    @PostMapping("/login")
    public R userLogin(@RequestBody UserLoginRequest userLoginRequest) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String username = userLoginRequest.getUsername();
        long expirationTime = System.currentTimeMillis() + 60 * 60 * 1000;
        String userToken = userTokenDES.encrypt(RisingSecretKey.SECRET_KEY  +  "-" + username + "-" + expirationTime);
        return R.ok().data("token",userToken);
    }

    @PostMapping("/queryCurrentUser")
    public R queryCurrentUser(@RequestBody Map<String,String> userToken){

        return R.ok();
    }
}
