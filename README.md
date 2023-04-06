## 项目开发手册

### Step1-环境准备
众所周知，Java开发需要安装JDK（Java Development Kit），详情可查看[docs/Step1-环境准备.md](docs/Step1-环境准备.md)

### Step2-创建项目
选择 springboot + Maven完成项目框架搭建和依赖管理。详情可查看[docs/Step2-创建项目.md](docs/Step2-创建项目.md)

### Step3-编写接口
前后端分离，是顺应了互联网发展多样化的潮流。 后端通过提供一系列可以实现不同业务功能的接口，就可以让不同的前端、甚至外部系统过来对接。  
后端的接口选择遵循restful风格，在controller层对外开放。详情可查看[docs/Step3-编写接口.md](docs/Step3-编写接口.md)

### Step4-数据存储
之前的步骤中，service层处理业务逻辑时，数据都是代码内部进行的处理，未做数据存储持久化，而在实际项目中，我们会选择将数据存储在数据库中，本工程选择使用mysql作为数据存储的数据库，使用mybatis plus完成数据库操作。详情可查看[docs/Step4-数据存储.md](docs/Step4-数据存储.md)

### Step6-接口文档
接口文档是当前前后端分离项目中必不可少的工具，在前后端开发之前，后端要先出接口文档，前端根据接口文档来进行项目的开发，双方开发结束后在进行联调测试；本工程采用swagger来完成接口文档的自动生成。详情可查看[docs/Step6-接口文档.md](docs/Step5-接口文档.md)