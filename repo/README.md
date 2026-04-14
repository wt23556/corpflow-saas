# CorpFlow SaaS - 企业级办公SaaS系统

CorpFlow SaaS 是基于 Spring Boot + Vue 3 开发的企业级办公SaaS系统，支持多租户隔离、员工管理、考勤统计、审批流程、数据报表导出等功能。

## 技术栈

### 后端
- Java 17
- Spring Boot 2.7.x
- Spring Security + JWT
- Redis 6.x
- MySQL 8.0

### 前端
- Vue 3
- Element Plus
- Axios

### 部署
- Docker
- Docker Compose

## 项目结构

```
CorpFlow/
├── backend/          # Spring Boot 后端
├── frontend/         # Vue 3 前端
├── docker/           # Docker 配置文件
├── scripts/          # 数据库脚本和工具脚本
└── docker-compose.yml
```

## 快速开始

### 环境要求
- macOS/Linux
- Docker & Docker Compose
- Git

### 启动项目

```bash
# 克隆项目
git clone https://github.com/your-org/corpflow.git
cd corpflow

# 启动所有服务
docker-compose up -d

# 查看服务状态
docker-compose ps
```

### 访问地址
- 前端: http://localhost:8080
- 后端API: http://localhost:9000
- API文档: http://localhost:9000/swagger-ui.html

## 开发文档

详见各子模块 README
