# 图书馆管理系统（Library System）

## 一、项目简介
本项目是一个基于 Java Web 技术的图书馆管理系统，  
采用 JSP + Servlet + JDBC 的经典三层结构开发，实现了图书管理、
用户管理、借阅管理及借阅统计等功能。

系统主要面向图书馆管理员和普通读者使用，能够完成图书借阅与归还的
基本业务流程，适合作为 Java Web 课程设计或教学实验项目。

---

## 二、开发环境

- 操作系统：Windows 10 / Windows 11  
- 开发工具：Eclipse IDE  
- Web 服务器：Apache Tomcat 9.0  
- 数据库：MySQL 8.x  
- 开发语言：Java  
- 技术架构：JSP + Servlet + JDBC  

---

## 三、系统功能模块

### 1. 图书管理模块
- 添加图书信息
- 查询图书列表
- 删除图书
- 图书库存管理

### 2. 用户管理模块
- 添加用户
- 查询用户（支持按用户名模糊查询）
- 删除用户

### 3. 借阅管理模块
- 借书功能（库存校验）
- 还书功能
- 借阅记录查询
- 自动记录借书日期和还书日期

### 4. 借阅统计模块
- 按图书统计借阅次数（书名 + 借阅次数）
- 按用户统计借阅次数
- 统计已归还 / 未归还数量

---

## 四、数据库设计

系统使用 MySQL 数据库，主要包含以下三张表：

### 1. 图书表（book）
-id	图书编号（主键）
-name	书名
-author	作者
-publisher	出版社
-location	馆藏位置
-count	库存数量

### 2. 用户表（reader）
- id：用户编号
- username：用户名

### 3. 借阅表（borrow）
- id：借阅记录编号
- book_id：图书编号
- reader_id：用户编号
- borrow_date：借书日期
- return_date：还书日期

---

## 五、运行说明

### 1. 创建数据库

```sql
CREATE DATABASE library DEFAULT CHARACTER SET utf8;
### 2 创建数据表
CREATE TABLE book (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    count INT,
    author VARCHAR(100),
    publisher VARCHAR(100),	
    location VARCHAR(100),
    count	INT

);

CREATE TABLE reader (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50)
);

CREATE TABLE borrow (
    id INT PRIMARY KEY AUTO_INCREMENT,
    book_id INT,
    reader_id INT,
    borrow_date DATE,
    return_date DATE
);
###3. 配置数据库连接
在 DBUtil.java 中修改数据库连接配置：
String url = "jdbc:mysql://localhost:3306/library?useUnicode=true&characterEncoding=utf-8";
String user = "root";     #本机的数据库用户名
String password = "123456";     #本机数据库密码

###4. 部署运行项目
使用 Eclipse 导入项目
配置 Apache Tomcat 9.0
启动 Tomcat 服务器
在浏览器中访问系统
