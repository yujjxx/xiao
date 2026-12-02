-- ============================================================
-- 校园跑腿任务发布与接单系统 - 数据库脚本
-- 数据库: MySQL 8.x
-- ============================================================

CREATE DATABASE IF NOT EXISTS campus DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE campus;

-- ---------- 用户表 ----------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id`          INT          NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username`    VARCHAR(50)  NOT NULL COMMENT '用户名',
  `password`    VARCHAR(100) NOT NULL COMMENT '密码',
  `nickname`    VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
  `phone`       VARCHAR(20)  DEFAULT NULL COMMENT '手机号',
  `role`        VARCHAR(20)  NOT NULL DEFAULT 'STUDENT' COMMENT '角色: STUDENT/PUBLISHER/TAKER',
  `balance`     DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '账户余额',
  `rating`      DECIMAL(3,2)  NOT NULL DEFAULT 5.00 COMMENT '信用评分',
  `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- ---------- 任务表 ----------
DROP TABLE IF EXISTS `task`;
CREATE TABLE `task` (
  `id`          INT          NOT NULL AUTO_INCREMENT COMMENT '任务ID',
  `title`       VARCHAR(100) NOT NULL COMMENT '任务标题',
  `description` TEXT         COMMENT '任务详细描述',
  `task_type`   VARCHAR(30)  NOT NULL DEFAULT '代购' COMMENT '任务类型: 代购/代取/代送/其他',
  `location`    VARCHAR(200) COMMENT '任务地点',
  `reward`      DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '跑腿费(元)',
  `publisher_id`INT          NOT NULL COMMENT '发布者ID',
  `status`      VARCHAR(20)  NOT NULL DEFAULT 'PENDING' COMMENT '状态: PENDING(待接单)/ACCEPTED(已接单)/COMPLETED(已完成)/CANCELLED(已取消)',
  `taker_id`    INT          DEFAULT NULL COMMENT '接单者ID',
  `accept_time` DATETIME     DEFAULT NULL COMMENT '接单时间',
  `finish_time` DATETIME     DEFAULT NULL COMMENT '完成时间',
  `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  PRIMARY KEY (`id`),
  KEY `idx_publisher` (`publisher_id`),
  KEY `idx_taker` (`taker_id`),
  KEY `idx_status`   (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务表';

-- ---------- 结算/订单表 ----------
DROP TABLE IF EXISTS `order_info`;
CREATE TABLE `order_info` (
  `id`          INT           NOT NULL AUTO_INCREMENT COMMENT '结算ID',
  `task_id`     INT           NOT NULL COMMENT '任务ID',
  `publisher_id`INT           NOT NULL COMMENT '付款方(发布者)',
  `taker_id`    INT           NOT NULL COMMENT '收款方(接单者)',
  `amount`      DECIMAL(10,2) NOT NULL COMMENT '结算金额',
  `status`      VARCHAR(20)   NOT NULL DEFAULT 'UNPAID' COMMENT 'UNPAID(未支付)/PAID(已支付)/REFUNDED(已退款)',
  `pay_time`    DATETIME      DEFAULT NULL COMMENT '支付时间',
  `create_time` DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_task` (`task_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='结算表';

-- ---------- 评价表 ----------
DROP TABLE IF EXISTS `review`;
CREATE TABLE `review` (
  `id`          INT          NOT NULL AUTO_INCREMENT COMMENT '评价ID',
  `task_id`     INT          NOT NULL COMMENT '任务ID',
  `reviewer_id` INT          NOT NULL COMMENT '评价人ID(发布者)',
  `reviewee_id` INT          NOT NULL COMMENT '被评价人ID(接单者)',
  `score`       TINYINT      NOT NULL DEFAULT 5 COMMENT '评分 1-5',
  `content`     VARCHAR(500) DEFAULT NULL COMMENT '评价内容',
  `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`),
  KEY `idx_task`   (`task_id`),
  KEY `idx_reviewee` (`reviewee_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评价表';

-- ---------- 初始化测试数据 ----------
INSERT INTO `user` (`username`, `password`, `nickname`, `phone`, `role`, `balance`, `rating`) VALUES
('admin',   '123456', '系统管理员', '13800000000', 'STUDENT',   500.00, 5.00),
('zhangsan','123456', '张三',       '13800000001', 'PUBLISHER', 300.00, 4.80),
('lisi',    '123456', '李四',       '13800000002', 'TAKER',     100.00, 4.60),
('wangwu',  '123456', '王五',       '13800000003', 'TAKER',     200.00, 4.90);

INSERT INTO `task` (`title`, `description`, `task_type`, `location`, `reward`, `publisher_id`, `status`) VALUES
('帮我从食堂带一份午餐', '一食堂二楼黄焖鸡，微辣，加个荷包蛋', '代购', '一食堂', 6.00, 2, 'PENDING'),
('代取快递到宿舍楼', '菜鸟驿站，取件码 8-2-2023，送到 3 号楼 502', '代取', '菜鸟驿站', 4.00, 2, 'PENDING'),
('送文件到行政楼', '惟实楼教室取一份文件送到行政楼203', '代送', '惟实楼教室', 10.00, 2, 'PENDING'),
('帮买一杯奶茶', '西门蜜雪冰城，珍珠奶茶少冰少糖', '代购', '西门蜜雪冰城', 5.00, 2, 'PENDING');

