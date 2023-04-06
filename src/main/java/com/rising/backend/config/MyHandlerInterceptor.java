package com.rising.backend.config;

import com.rising.backend.clients.response.R;
import com.rising.backend.utils.UserTokenOperate;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyHandlerInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("token");
        R checkTokenRes = new UserTokenOperate().checkToken(token);
        if(checkTokenRes.getSuccess()){
            return true;
        }else {
            response.setContentType("application/json;charset=UTF-8");
            response.getWriter().write(checkTokenRes.getMessage());
            return false;
        }
    }

    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) {
    }


    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
    }
}
