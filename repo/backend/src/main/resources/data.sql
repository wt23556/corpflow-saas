-- 初始化测试数据
-- 密码使用 BCrypt 加密，明文为: 123456
-- 加密值: $2a$10$H197gDuOohJhSVEvkb0Q2OeNyhK7AsfqVvRxQ/0eiSu2P7pgGOzAG

INSERT INTO sys_user (id, tenant_id, username, password, email, phone, real_name, avatar, status, role, department_id, create_time, update_time) VALUES
(1, 1, 'admin', '$2a$10$H197gDuOohJhSVEvkb0Q2OeNyhK7AsfqVvRxQ/0eiSu2P7pgGOzAG', 'admin@corpflow.com', '13800138000', '系统管理员', NULL, 1, 'ADMIN', 1, NOW(), NOW()),
(2, 1, 'user', '$2a$10$H197gDuOohJhSVEvkb0Q2OeNyhK7AsfqVvRxQ/0eiSu2P7pgGOzAG', 'user@corpflow.com', '13800138001', '普通用户', NULL, 1, 'USER', 2, NOW(), NOW());

INSERT INTO sys_tenant (id, name, code, status, create_time, update_time) VALUES
(1, '默认租户', 'default', 1, NOW(), NOW());
