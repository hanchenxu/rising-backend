## Step1-环境准备
作者使用的是Mac，所以环境准备主要记录Mac下如何进行，Linux环境准备将会在部署阶段介绍，Windows环境准备可参考Google/baidu。

### 1. JDK下载
在[Oracle官网](https://www.oracle.com/java/technologies/downloads/)选择对应的版本下载即可

### 2. JDK安装
双击JDK安装包，然后按照提示流程一步步操作，直到安装完成即可。

### 3. Java配置环境变量

#### 3.1 打开终端
- 如果是第一次配置环境变量，使用命令 touch .bash_profile 创建一个名为**.bash_profile** 隐藏配置文件;
- 如果不是第一次配置环境变量，使用命令 open .bash_profile 打开配置文件；

#### 3.2 修改配置文件
在配置文件中输入下面的内容
```linux
JAVA_HOME=/Library/Java/JavaVirtualMachines/jdk1.8.0_131.jdk/Contents/Home
PATH=$JAVA_HOME/bin:$PATH:.
CLASSPATH=$JAVA_HOME/lib/tools.jar:$JAVA_HOME/lib/dt.jar:.
export JAVA_HOME
export PATH
export CLASSPATH
```
保存关闭配置文件，注意：JAVA_HOME的值是JDK安装目录下Home的路径。

#### 3.3 配置文件生效
使用命令 source .bash_profile 使配置文件生效。

#### 3.4 检测环境是否安装成功
输入命令 java -version ，查看JDK的版本，如果输出JDK的版本号，说明JDK环境变量配置成功。

### 4. 拓展
- Contents目录下的Home文件夹是JDK的根目录；
- bin目录下存放的是用于开发的一些终端命令工具，例如：javac、java等命令；
- db目录下是Java开发的一个开源的关系型数据库；
- include目录下是一些C语言的头文件；
- jre目录下是JDK所依赖的Java运行时；
- lib目录下存放JDK开发工具所依赖的一些库文件；
- man目录下存放JDK开发工具的说明文档。