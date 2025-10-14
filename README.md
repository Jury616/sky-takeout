# 校园外卖系统-designed by Jury
## 技术栈：SpringBoot+MyBatis+MySQL+Redis+JWT+WebSocket+Nginx+Aliyun OSS
- 基于 JWT 和 Spring Interceptor 实现了一套轻量级的认证和授权系统。
- 开发了管理端员工、分类、菜品、套餐的增删改查接口，其中图片上传功能通过集成阿里云 OSS 实现。
- 开发了用户端完整下单流程，包括地址管理、点单下单、支付催单的功能，使用 SpringTask 自动处理超时订单;通
- 过引入 Redis 缓存，提高了用户端的菜品查询速度。
- 使用 WebSocket 技术，实现了当用户下单时，管理后台能够实时收到语音提醒和订单信息弹窗。
- 使用 AOP 与自定义注解实现了对数据库实体的创建时间、更新时间等公共字段的自动填充。
