## Step7 - 异常处流
日常开发过程中，难免有的程序会因为某些原因抛出异常，而这些异常一般都是利用try ，catch的方式处理异常或者throw，throws的方式抛出异常不管。这种方法对于程序员来说处理也比较麻烦，对客户来说也不太友好，所以我们希望既能方便程序员编写代码，不用过多的自己去处理各种异常编写重复的代码又能提升用户的体验，这时候全局异常处理就显得很重要也很便捷了，是一种不错的选择。

### 1. 全局异常捕获
因为现在主流的都是前后端分离的项目，所以我们的异常处理也根据前后端分离来讲述。  
Springboot对于异常的处理也做了不错的支持，它提供了一个 @ControllerAdvice注解以及 @ExceptionHandler注解，前者是用来开启全局的异常捕获，后者则是说明捕获哪些异常，对那些异常进行处理。
```java
@ControllerAdvice
public class MyExceptionHandler {

    @ExceptionHandler(value =Exception.class)
      public String exceptionHandler(Exception e){
        System.out.println("发生了一个异常"+e);
             return e.getMessage();
      }
}
```
上面这段代码表示，只要是代码运行过程中有异常就会进行捕获，并输出出这个异常。

### 2. 统一结果返回与统一异常
- 自定义异常处理类
```java
package com.rising.backend.config.handler;

public class DefinitionException  extends RuntimeException{
    protected Integer errorCode;
    protected String errorMsg;

    public DefinitionException(){

    }
    public DefinitionException(Integer errorCode, String errorMsg) {
        this.errorCode = errorCode;
        this.errorMsg = errorMsg;
    }

    public Integer getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(Integer errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMsg() {
        return errorMsg;
    }

    public void setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
    }
}
```
- 自定义异常返回数据格式
```java
public class R {
    // ...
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
```
- 自定义全局异常处理类
```java
package com.rising.backend.config.handler;

import com.rising.backend.clients.response.R;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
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
    @ExceptionHandler(value = Exception.class)
    @ResponseBody
    public R exceptionHandler( Exception e) {
        return R.otherError(e);
    }
}
```
- 404异常特殊处理
默认情况下，SpringBoot是不会抛出404异常的，所以**@ControllerAdvice**也不能捕获到404异常。我们可以通过以下配置来让这个注解能捕获到404异常。
```yaml
spring.mvc.throw-exception-if-no-handler-found=true
spring.web.add-mappings=false
```
此时，异常就会被捕获并经过统一处理，返回给前端的数据也与正常请求结果保持一致。
