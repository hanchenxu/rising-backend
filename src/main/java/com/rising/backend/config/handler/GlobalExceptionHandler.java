package com.rising.backend.config.handler;

import com.rising.backend.clients.response.R;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice(basePackages = "com.rising.backend.controllers")
public class GlobalExceptionHandler {

    /**
     * 处理自定义异常
     *
     */
    @ExceptionHandler(value = DefinitionException.class)
    @ResponseBody
    public R bizExceptionHandler(DefinitionException e) {
        return R.defineError(e);
    }

    /**
     * 处理其他异常
     *
     */
//    @ExceptionHandler(value = Exception.class)
//    @ResponseBody
//    public R exceptionHandler( Exception e) {
//        System.out.println(e);
//        return R.otherError(e);
//    }
}
