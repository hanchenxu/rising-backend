package com.rising.backend.utils;

import com.rising.backend.clients.enums.RisingSecretKey;
import com.rising.backend.clients.response.R;


import java.util.Objects;

import static java.lang.Long.parseLong;

public class UserTokenOperate {
    public R checkToken(String token) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String[] tokenArr;
        try {
            String tokenInfo = userTokenDES.decrypt(token);
            tokenArr = tokenInfo.split("-");
            if (tokenArr.length != 3 || !Objects.equals(tokenArr[0], RisingSecretKey.SECRET_KEY)) {
                return R.error().message("Token格式错误，请重新登录！");
            } else if (System.currentTimeMillis() > parseLong(tokenArr[2])) {
                return R.error().message("Token已过期，请重新登录！");
            }
        } catch (Exception e) {
            return R.error().message("Token格式错误，请重新登录！");
        }
        return R.ok();
    }

    public String createToken (String userId) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        long expirationTime = System.currentTimeMillis() + 60 * 60 * 1000;
        return userTokenDES.encrypt(RisingSecretKey.SECRET_KEY  +  "-" + userId + "-" + expirationTime);
    }

    public Integer queryUserIdByToken(String token) throws Exception {
        UserTokenDES userTokenDES = new UserTokenDES();
        String[] tokenArr;
        try {
            String tokenInfo = userTokenDES.decrypt(token);
            tokenArr = tokenInfo.split("-");
            if (tokenArr.length != 3 || !Objects.equals(tokenArr[0], RisingSecretKey.SECRET_KEY)) {
                return null;
            } else if (System.currentTimeMillis() > parseLong(tokenArr[2])) {
                return null;
            }
            return Integer.valueOf(tokenArr[1]);
        } catch (Exception e) {
            return null;
        }
    }
}
