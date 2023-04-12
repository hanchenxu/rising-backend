## Step3-编写接口

### 1. 创建包
在 com/rising/backend 文件夹下，新建package：controller
### 2. 创建类
在 com/rising/backend/controller下，新建Class：UserController.java
### 3. controller层实现

```java
package com.rising.backend.controllers;

import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.R;
import com.rising.backend.services.RisingUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping(value = "/backend/user")
@CrossOrigin
public class UserController {

    @Autowired
    RisingUserService risingUserService;

    @PostMapping("/checkToken")
    public R checkToken(@RequestBody Map<String, String> userToken) throws Exception {
        return userService.checkToken(userToken);
    }

    @PostMapping("/login")
    public R userLogin(@RequestBody UserLoginRequest userLoginRequest) throws Exception {
        return userService.userLogin(userLoginRequest);
    }

    @PostMapping("/queryCurrentUser")
    public R queryCurrentUser(@RequestBody Map<String, String> userToken) throws Exception {
        return userService.queryCurrentUser(userToken);
    }
}
```
- 在实现类中，我们通过 @RestController 表示该类为controller，通过@RequestMapping(value = "/backend/user")定义了URL前缀路径，通过@CrossOrigin 注解容许接口跨域访问。
- 通过@Autowired注解注入UserService，将所有的业务逻辑放在service层处理，controller只负责接口的定义。
### 4. service层实现
1. 在 com/rising/backend 文件夹下，新建package：services
2. 在 com/rising/backend/services下，新建Interface：UserService.java

```java
package com.rising.backend.services;

import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.R;

import java.util.Map;

public interface UserService {
    R checkToken(Map<String, String> userToken) throws Exception;

    R userLogin(UserLoginRequest userLoginRequest) throws Exception;

    R queryCurrentUser(Map<String, String> userToken) throws Exception;
}
```
3. 在 com/rising/backend/services下，新建package：impl
4. 在 com/rising/backend/services/impl下，新建实现类：UserServiceImpl.java

```java
package com.rising.backend.services.impl;

import com.rising.backend.clients.enums.RisingSecretKey;
import com.rising.backend.clients.request.UserLoginRequest;
import com.rising.backend.clients.response.CurrentUser;
import com.rising.backend.clients.response.R;
import com.rising.backend.services.RisingUserService;
import com.rising.backend.utils.UserTokenDES;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Objects;

import static java.lang.Long.parseLong;

@Service
public class UserServiceImpl implements RisingUserService {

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
        if (!username.equals(password)) {
            return R.error().message("账号密码错误！");
        }
        UserTokenDES userTokenDES = new UserTokenDES();

        long expirationTime = System.currentTimeMillis() + 60 * 60 * 1000;
        String userToken = userTokenDES.encrypt(RisingSecretKey.SECRET_KEY + "-" + username + "-" + expirationTime);
        return R.ok().data("token", userToken);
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
        return R.ok().data("currentUser", user);
    }
}
```
