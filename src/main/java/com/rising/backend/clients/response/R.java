package com.rising.backend.clients.response;

import com.rising.backend.clients.enums.ResultCode;
import com.rising.backend.config.handler.DefinitionException;
import lombok.Data;

import java.util.HashMap;
import java.util.Map;

@Data
public class R {
    private Boolean success;
    private Integer code;
    private String message;
    private Map<String, Object> data = new HashMap<>();

    //把构造方法私有
    private R() {
    }

    public R(Boolean success, Integer code, String message) {
        this.success = success;
        this.code = code;
        this.message = message;
    }

    //成功静态方法
    public static R ok() {
        R r = new R();
        r.setSuccess(true);
        r.setCode(ResultCode.SUCCESS);
        r.setMessage("成功");
        return r;
    }

    //失败静态方法
    public static R error() {
        R r = new R();
        r.setSuccess(false);
        r.setCode(ResultCode.ERROR);
        r.setMessage("失败");
        return r;
    }

    public R success(Boolean success) {
        this.setSuccess(success);
        return this;
    }

    public R message(String message) {
        this.setMessage(message);
        return this;
    }

    public R code(Integer code) {
        this.setCode(code);
        return this;
    }

    public R data(String key, Object value) {
        this.data.put(key, value);
        return this;
    }

    public R data(Map<String, Object> map) {
        this.setData(map);
        return this;
    }

    // 自定义异常返回结果
    public static R defineError(DefinitionException de){
        R r = new R();
        r.setCode(de.getErrorCode());
        r.setSuccess(false);
        r.setMessage(de.getErrorMsg());
        r.setData(null);
        return r;
    }
    // 其他异常处理方法返回的结果
    public static R otherError(Exception e){
        R r = new R();
        r.setSuccess(false);
        r.setCode(ResultCode.ERROR);
        r.message("服务产生异常："+e.getMessage());
        r.setData(null);
        return r;
    }
}
