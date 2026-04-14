# 任务说明：CorpFlow SaaS 企业级办公系统 macOS Docker 环境 Bug 修复

## 项目背景
CorpFlow SaaS 是基于 Spring Boot + Vue 3 开发的企业级办公SaaS系统，支持多租户隔离、员工管理、考勤统计、审批流程、数据报表导出等功能。

## 技术栈
- 后端：Java 17 + Spring Boot 2.7.x + Spring Security + JWT + Redis 6.x + MySQL 8.0
- 前端：Vue 3 + Element Plus + Axios
- 部署：Docker（macOS/Linux 环境） + Docker Compose
- 版本控制：Git

## 任务目标
在 macOS Docker 环境下完成以下工作：
1. 排查并修复系统部署和运行中的 Bug
2. 确保系统各模块正常运行
3. 验证前后端联调、数据库连接、缓存连接等功能

## 环境要求
- macOS / Linux
- Docker & Docker Compose
- 至少 4GB 可用内存
- 至少 10GB 可用磁盘空间

## 快速开始
```bash
# 进入项目目录
cd repo

# 启动所有服务
docker-compose up -d

# 查看服务状态
docker-compose ps

# 查看日志
docker-compose logs -f
```

## 访问地址
- 前端: http://localhost:8080
- 后端API: http://localhost:9000
- API文档: http://localhost:9000/swagger-ui.html

## 默认账号
- 用户名: admin
- 密码: 123456
