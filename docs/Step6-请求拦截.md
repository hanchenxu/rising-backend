## Step7 - 请求拦截
在接口请求中，我们需要对请求做判断，如：是否携带了符合要求的token，在各个接口实现中做判断不合理，我们可以利用拦截器进行实现。

### 1. 过滤器、拦截器、AOP、ControllerAdvcie

#### 1.1 过滤器Filter
过滤器Filter的简单介绍如下：
- 来自J2EE中的Servlet技术；
- 实现原理：基于servlet的函数回调实现；
- 只可以获取到请求中的request和response，无法获取到响应方法的信息；
- 可以拦截所有请求；
- 支持使用xml配置和注解配置；
- 应用场景：权限认证、敏感词检测、访问日志记录等；

过滤器Filter的简单使用如下：
- 实现 Filter 接口，重写 doFilter 方法；
- 放行请求时调用chain.doFilter()方法；
- 启用该过滤器，有三种方式：
    - 第一种：比较原始的xml配置（太古老了，不做介绍）；
    - 第二种：使用注解 @WebFilter() ，并在启动类上添加@ServletComponentScan注解使用（建议使用这种）；
    - 第三种：直接使用@Component注解（@WebFilter配置的路径会失效）；

#### 1.2 拦截器Interceptor
拦截器Interceptor的简单介绍如下：
- 来自Spring，不依赖于servlet容器，但依赖于Spring；
- 实现原理：通过反射机制，动态代理实现；
- 可以获取到Spring中存在的Bean，通过注入的方式；
- 只对action请求起作用，并可以获取到action请求的上下文；
- 应用场景：访问日志、权限管理等（与过滤器差不多）；

拦截器Interceptor的简单使用如下：
- 实现 HandlerInterceptor 接口 或 继承 HandlerInterceptorAdapter 类，建议使用接口；
- 实现 preHandle 方法（在处理请求前运行），实现 postHandle 方法（在处理请求完毕后运行）；
- 再新建一个类，继承 WebMvcConfigurer 接口，再实现addInterceptors方法，并在方法中注册该拦截器、配置拦截路径（不配置默认拦截所有请求）；

#### 1.3 ControllerAdvice
ControllerAdvice的简单介绍如下：
- 来自Spring，依赖于Spring；
- 应用场景：全局异常处理（配合自定义异常效果更佳）、数据绑定、数据预处理；
- 可以使用注解@ControllerAdvice，实现 ResponseBodyAdvice、RequestBodyAdvice 等接口，用于web项目的返回数据加强；

拦截器Interceptor的简单使用如下：
- 创建一个类，给类加上注解@RestControllerAdvice；
- 写一个方法，给方法加上注解 @ExceptionHandler(Exception.class) ，括号里写要拦截的异常，方法的参数也是这个异常或者这个异常的父类；
- 在方法中写对该异常的处理；

#### 1.4 AOP
AOP的简单介绍如下：
- AOP是一种面向切面编程的实现，实现的方式还挺多的，有SpringAOP，也有AspectJ、CGLIB等；
- 现原理：基于动态代理或静态代理；
- 细粒度的拦截，可以获取到切入方法的参数等上下文数据，配合注解使用非常的舒服；
- 应用场景：一般用于方法的加强，比如方法级别的权限控制、日志输出、读取写入缓存、方法调用次数限制等；

AOP的简单使用如下：
- 创建一个类，给类加上@Aspect 和 @Component注解；
- 定义切入点 @Pointcut() ，可以定义在注解上（使用注解的类或方法即切入点），也可以直接指定切入的范围；
- 根据需要定义 @Before("pointcut()") 和 @After("pointcut()")，然后在内部写处理逻辑；

通过上面的介绍和比较，我们最终选择 拦截器Interceptor 做请求拦截。

### 2. 拦截器 Interceptor 实现
拦截器代码
```java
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
```
配置类代码
```java
package com.rising.backend.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class MyWebMvcConfig implements WebMvcConfigurer {
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        //拦截
        registry.addInterceptor(new MyHandlerInterceptor())
                // 对所有请求进行拦截
                .addPathPatterns("/**")
                // 排除 登录、注册、重置密码等 请求
                .excludePathPatterns("/backend/user/**");
    }
}
```