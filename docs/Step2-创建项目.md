## Step2-创建项目

### 1. springboot 介绍
- spring Boot 是 Pivotal 团队在 Spring 的基础上提供的一套全新的开源框架，其目的是为了简化 Spring 应用的搭建和开发过程。Spring Boot 去除了大量的 XML 配置文件，简化了复杂的依赖管理。
- Spring Boot 具有 Spring 一切优秀特性，Spring 能做的事，Spring Boot 都可以做，而且使用更加简单，功能更加丰富，性能更加稳定而健壮。随着近些年来微服务技术的流行，Spring Boot 也成了时下炙手可热的技术。
- Spring Boot 集成了大量常用的第三方库配置，Spring Boot 应用中这些第三方库几乎可以是零配置的开箱即用（out-of-the-box），大部分的 Spring Boot 应用都只需要非常少量的配置代码（基于 Java 的配置），开发者能够更加专注于业务逻辑。  
- 详细文档可前往[官网](https://docs.spring.io/spring-boot/docs/current/reference/html/index.html)查看。

### 2. maven 安装配置
#### 2.1 maven 介绍
- Apache Maven是一个软件项目管理和理解工具。基于项目对象模型（POM）的概念，Maven可以从中心信息中管理项目的构建、报告和文档。
- 详细文档可前往[官网](https://maven.apache.org/)查看。
#### 2.2 maven 安装
和 JDK 的安装相同，本文以 Mac 为示例：
- 安装方法一：brew一键安装 
  - 在终端输入命令 brew install maven，并自动配置好了环境变量
  - 可以输入 mvn -v 查看版本
- 安装方法二：官网下载，手动安装
  - 官网下载并解压Maven，打开Maven官网下载页面：http://maven.apache.org/download.cgi，选择你需要的版本进行下载；
  - 解压下载的安装包到某一目录，比如：/usr/local/
  - 配置环境变量，打开.bash_profile文件，在此文件中添加设置环境变量的命令
    ```linux
      export M2_HOME=/usr/local/apache-maven-3.6.0
      export PATH=${PATH}:${M2_HOME}/bin
    ```
  - 执行以下命令使配置生效：source ~/.bash_profile
  - 查看配置是否生效，输入：mvn -v命令，输出 Maven 信息即表示安装配置成功。

### 3. 创建项目
在 idea 中直接创建 spring boot 项目即可，在此不做过多介绍。