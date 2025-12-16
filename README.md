# YOJ 后端微服务项目

## 项目简介

YOJ（Yang Online Judge）是一个基于微服务架构的在线判题系统，参考了主流 OJ 平台的设计理念，采用 Spring Cloud Alibaba 技术栈构建。该项目旨在提供一个稳定、高效、易扩展的在线编程练习平台。

## 技术栈

- **后端框架**: Spring Boot 2.6.13 + Spring Cloud 2021.0.5 + Spring Cloud Alibaba 2021.0.5.0
- **注册中心/配置中心**: Nacos
- **服务熔断/限流**: Sentinel
- **负载均衡**: Spring Cloud LoadBalancer
- **远程调用**: OpenFeign
- **数据库**: MySQL 8.0
- **ORM框架**: MyBatis Plus 3.5.2
- **缓存**: Redis
- **API文档**: Knife4j (Swagger3)
- **工具类**: Hutool, Apache Commons Lang3, Gson
- **构建工具**: Maven

## 微服务架构

项目采用模块化设计，拆分为以下微服务模块：

| 模块名称 | 端口 | 功能描述 |
|---------|------|---------|
| [yoj-backend-gateway](./yoj-backend-gateway) | 8101 | API网关，负责路由转发和统一认证 |
| [yoj-backend-user-service](./yoj-backend-user-service) | 8102 | 用户服务，处理用户注册、登录等 |
| [yoj-backend-question-service](./yoj-backend-question-service) | 8103 | 题目服务，管理题目信息 |
| [yoj-backend-judge-service](./yoj-backend-judge-service) | 8104 | 判题服务，负责执行代码并返回结果 |
| [yoj-backend-common](./yoj-backend-common) | - | 公共模块，包含通用异常处理、工具类等 |
| [yoj-backend-model](./yoj-backend-model) | - | 实体模型模块，定义数据传输对象(DTO)和持久化实体 |
| [yoj-backend-service-client](./yoj-backend-service-client) | - | Feign客户端模块，定义各服务间的调用接口 |

## 功能特性

- 用户注册、登录、权限管理
- 编程题目发布与管理
- 在线代码编辑器与提交
- 多语言支持（Java、C++、Python等）
- 代码沙箱安全执行环境
- 自动化测试用例判题
- 判题结果详细分析（通过、编译错误、运行超时等）
- 微服务间通信与负载均衡
- 统一API网关入口

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis
- Nacos Server
- Sentinel Dashboard (可选)

### 部署步骤

1. 导入数据库脚本：
   ```bash
   # 在MySQL中创建数据库并导入表结构
   CREATE DATABASE yuoj;
   ```

2. 修改各服务配置文件中的数据库和中间件连接信息：
   - [application.yml](./yoj-backend-user-service/src/main/resources/application.yml) 中修改数据库和Redis配置

3. 启动Nacos服务注册中心

4. 按顺序启动各个微服务应用：
   ```
   yoj-backend-user-service
   yoj-backend-question-service
   yoj-backend-judge-service
   yoj-backend-gateway
   ```

5. 访问API文档：
   ```
   http://localhost:8101/api/doc.html
   ```

## 模块说明

### 公共模块 (yoj-backend-common)
存放通用代码，包括：
- 异常处理机制
- 响应封装类
- 工具类方法
- 常量定义

### 模型模块 (yoj-backend-model)
定义所有业务相关的数据模型：
- 用户、题目、提交记录等实体类
- DTO对象用于服务间数据传输
- 枚举类型定义
- VO视图对象

### 服务客户端 (yoj-backend-service-client)
定义各服务间通过OpenFeign进行调用的接口。

### 用户服务 (yoj-backend-user-service)
负责用户相关功能：
- 用户注册、登录
- 用户信息管理
- 权限验证

### 题目服务 (yoj-backend-question-service)
管理题目相关信息：
- 题目的增删改查
- 题目标签分类
- 提交记录查询

### 判题服务 (yoj-backend-judge-service)
核心判题逻辑：
- 代码沙箱执行环境管理
- 判题策略实现
- 判题结果分析

### 网关服务 (yoj-backend-gateway)
API网关：
- 请求路由分发
- 身份验证
- 限流控制

## 开发规范

1. 所有接口遵循RESTful风格设计
2. 服务间调用使用Feign Client
3. 异常处理统一通过GlobalExceptionHandler
4. 数据库操作使用MyBatis Plus
5. 日志记录使用Slf4j

## 代码沙箱

判题服务使用代码沙箱来安全地执行用户提交的代码，目前支持多种沙箱实现：
- 示例沙箱（ExampleCodeSandbox）：用于演示
- 远程沙箱（RemoteCodeSandbox）：实际生产使用的远程安全环境
- 第三方沙箱（ThirdPartyCodeSandbox）：集成第三方判题服务

可通过配置文件切换不同的沙箱实现。

## 贡献指南

欢迎提交Issue和Pull Request来改进本项目。

## 许可证

本项目仅供学习交流使用。