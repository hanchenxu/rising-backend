## Step4-数据存储
### 1. mysql 介绍与使用
#### 1.1 mysql 介绍
- MySQL是一个关系型数据库管理系统，由瑞典MySQL AB 公司开发，属于 Oracle 旗下产品。MySQL 是最流行的关系型数据库管理系统之一，在 WEB 应用方面，MySQL是最好的 RDBMS (Relational Database Management System，关系数据库管理系统) 应用软件之一。
- MySQL是一种关系型数据库管理系统，关系数据库将数据保存在不同的表中，而不是将所有数据放在一个大仓库内，这样就增加了速度并提高了灵活性。
- MySQL所使用的 SQL 语言是用于访问数据库的最常用标准化语言。MySQL 软件采用了双授权政策，分为社区版和商业版，由于其体积小、速度快、总体拥有成本低，尤其是开放源码这一特点，一般中小型和大型网站的开发都选择 MySQL 作为网站数据库。
- 详情可查看[官网](https://www.mysql.com/)
#### 1.2 mysql安装
不同的操作系统有不同的安装方法，本文不在此赘述，可参考google/baidu，个人建议使用docker安装，快速、便捷。
#### 1.3 mysql使用
1. pom.xml 添加 mysql 依赖
```xml
<dependency>
    <groupId>mysql</groupId>
    <artifactId>mysql-connector-java</artifactId>
    <version>8.0.28</version>
</dependency>
```
2. src/main/resources/application.yaml文件配置mysql属性
```yaml
spring:
  datasource:
    driver-class-name: com.mysql.cj.jdbc.Driver
    url: jdbc:mysql://xxx.xx.xxx.xxx:3306/xxx?useUnicode=true&characterEncoding=utf-8&nullCatalogMeansCurrent=true
    username: xxxx
    password: xxxx
```
3. 启动工程

### 2. mybatis plus 介绍与使用
#### 2.1 mybatis plus 介绍
MyBatis-Plus (opens new window)（简称 MP）是一个 MyBatis (opens new window)的增强工具，在 MyBatis 的基础上只做增强不做改变，为简化开发、提高效率而生。[官网](https://baomidou.com/pages/24112f/)
#### 2.2 mybatis plus 使用
1. pom.xml添加 mybatis plus 依赖
```xml
<dependencys>
    <dependency>
        <groupId>com.baomidou</groupId>
        <artifactId>mybatis-plus-boot-starter</artifactId>
        <version>3.4.0</version>
    </dependency>
    <dependency>
        <groupId>com.baomidou</groupId>
        <artifactId>mybatis-plus-generator</artifactId>
        <version>3.4.1</version>
    </dependency>
    <dependency>
        <groupId>org.freemarker</groupId>
        <artifactId>freemarker</artifactId>
        <version>2.3.30</version>
    </dependency>
</dependencys>
```
2. 修改 application.yaml
```yaml
mybatis-plus:
  mapper-locations: classpath:mappers/xml/*.xml
```
- 备注：主程序启动类需要增加@MapperScan()注解：@MapperScan("com.rising.backend.mappers")
3. 创建 DTO
- 在com/rising/backend/clients下，创建dto文件夹，新增UserDTO.java
```java
@Data
@EqualsAndHashCode(callSuper = false)
@TableName("galaxy_user")
public class UserDTO {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @TableField("username")
    private String userName;
}
```
4. 创建 mapper
- 在com/rising/backend文件夹下，创建mappers文件夹
- 在com/rising/backend/mappers文件夹下新建UserMapper.java
```java
package com.rising.backend.mappers;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.rising.backend.clients.dto.UserDTO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<UserDTO> {
}
```
- 在com/rising/backend/mappers文件夹下新建xml文件夹
- 在com/rising/backend/mappers/xml文件夹下新建UserMapper.xml
```xml
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE mapper PUBLIC "-//mybatis.org//DTD Mapper 3.0//EN" "http://mybatis.org/dtd/mybatis-3-mapper.dtd">
<mapper namespace="com.rising.backend.mappers.UserMapper">

</mapper>
```
5. service 继承 Iservice
```java
public interface UserService extends IService<UserDTO> {}
```
6. serviceImpl 继承 ServiceImpl
```java
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,UserDTO> implements UserService {
```
7. service 使用 mapper
```java
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper,UserDTO> implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public R queryCurrentUser(Map<String, String> userToken)  {
        
        UserDTO userDTO = userMapper.selectById(6);
        return R.ok().data("userDTO",userDTO);
    }
}
```