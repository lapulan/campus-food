-- ============================================
-- 校园外卖点单平台数据库脚本
-- 数据库：campus_food
-- 编码：utf8mb4
-- ============================================

CREATE DATABASE IF NOT EXISTS campus_food
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE campus_food;

-- 用户表
CREATE TABLE `user` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '用户ID',
  `username` VARCHAR(50) NOT NULL COMMENT '用户名',
  `password` VARCHAR(64) NOT NULL COMMENT '密码（MD5加密）',
  `phone` VARCHAR(20) NOT NULL COMMENT '手机号',
  `avatar` VARCHAR(200) COMMENT '头像URL',
  `role` TINYINT DEFAULT 0 COMMENT '角色：0-用户，1-商家，2-管理员',
  `status` TINYINT DEFAULT 1 COMMENT '状态：0-禁用，1-正常',
  `deleted` TINYINT DEFAULT 0 COMMENT '逻辑删除：0-正常，1-删除',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_phone` (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 商家表
CREATE TABLE `merchant` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '关联用户ID',
  `name` VARCHAR(100) NOT NULL COMMENT '商家名称',
  `address` VARCHAR(200) NOT NULL COMMENT '商家地址',
  `phone` VARCHAR(20) NOT NULL COMMENT '联系电话',
  `category` VARCHAR(50) COMMENT '经营品类',
  `logo` VARCHAR(200) COMMENT '商家Logo',
  `rating` DECIMAL(2,1) DEFAULT 5.0 COMMENT '评分',
  `status` TINYINT DEFAULT 0 COMMENT '状态：0-待审核，1-营业中，2-休息',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  KEY `idx_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='商家表';

-- 菜品分类表
CREATE TABLE `category` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `merchant_id` BIGINT NOT NULL COMMENT '所属商家ID',
  `name` VARCHAR(50) NOT NULL COMMENT '分类名称',
  `sort_order` INT DEFAULT 0 COMMENT '排序号',
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品分类表';

-- 菜品表
CREATE TABLE `dish` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `merchant_id` BIGINT NOT NULL COMMENT '所属商家ID',
  `category_id` BIGINT COMMENT '分类ID',
  `name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
  `price` DECIMAL(10,2) NOT NULL COMMENT '价格',
  `image` VARCHAR(200) COMMENT '菜品图片',
  `description` VARCHAR(500) COMMENT '描述',
  `status` TINYINT DEFAULT 1 COMMENT '状态：0-下架，1-上架',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='菜品表';

-- 购物车表
CREATE TABLE `cart` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `merchant_id` BIGINT NOT NULL COMMENT '商家ID',
  `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
  `quantity` INT NOT NULL DEFAULT 1 COMMENT '数量',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  UNIQUE KEY `uk_user_dish` (`user_id`, `dish_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='购物车表';

-- 订单表
CREATE TABLE `orders` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `merchant_id` BIGINT NOT NULL COMMENT '商家ID',
  `order_no` VARCHAR(32) NOT NULL COMMENT '订单编号',
  `total_amount` DECIMAL(10,2) NOT NULL COMMENT '订单总金额',
  `status` TINYINT DEFAULT 0 COMMENT '状态：0-待支付，1-已支付，2-已接单，3-配送中，4-待确认，5-已完成',
  `address` VARCHAR(200) NOT NULL COMMENT '配送地址',
  `remark` VARCHAR(500) COMMENT '备注',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  `pay_time` DATETIME COMMENT '支付时间',
  UNIQUE KEY `uk_order_no` (`order_no`),
  KEY `idx_user_id` (`user_id`),
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单表';

-- 订单明细表
CREATE TABLE `order_detail` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `order_id` BIGINT NOT NULL COMMENT '订单ID',
  `dish_id` BIGINT NOT NULL COMMENT '菜品ID',
  `dish_name` VARCHAR(100) NOT NULL COMMENT '菜品名称',
  `price` DECIMAL(10,2) NOT NULL COMMENT '单价',
  `quantity` INT NOT NULL COMMENT '数量',
  KEY `idx_order_id` (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单明细表';

-- 评价表
CREATE TABLE `review` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT,
  `order_id` BIGINT NOT NULL COMMENT '订单ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `merchant_id` BIGINT NOT NULL COMMENT '商家ID',
  `rating` INT NOT NULL COMMENT '评分（1-5）',
  `content` VARCHAR(500) COMMENT '评价内容',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP,
  KEY `idx_merchant_id` (`merchant_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='评价表';

-- ============================================
-- 测试数据
-- ============================================

INSERT INTO `user` (`username`, `password`, `phone`, `role`) VALUES
('管理员', 'e10adc3949ba59abbe56e057f20f883e', '13800138000', 2),
('测试用户', 'e10adc3949ba59abbe56e057f20f883e', '13800138001', 0),
('张三', 'e10adc3949ba59abbe56e057f20f883e', '13800138002', 0),
('李四', 'e10adc3949ba59abbe56e057f20f883e', '13800138003', 0);
-- 密码均为：123456

INSERT INTO `merchant` (`user_id`, `name`, `address`, `phone`, `category`, `rating`, `status`) VALUES
(1, '川味小厨', '校园东路12号', '13800138010', '中餐川菜', 4.8, 1),
(1, '快乐汉堡', '校园西路8号', '13800138011', '汉堡快餐', 4.5, 1),
(1, '兰州拉面', '校园南路6号', '13800138012', '面食', 4.6, 1),
(1, '鲜果茶饮', '校园北路3号', '13800138013', '饮品甜品', 4.9, 1),
(1, '东北饺子馆', '校园中路15号', '13800138014', '东北菜', 4.3, 1);

INSERT INTO `category` (`merchant_id`, `name`, `sort_order`) VALUES
(1, '热销推荐', 0), (1, '经典川菜', 1), (1, '汤品', 2),
(2, '汉堡套餐', 0), (2, '小食', 1), (2, '饮品', 2),
(3, '面食', 0), (3, '凉菜', 1),
(4, '鲜果茶', 0), (4, '奶茶', 1), (4, '甜品', 2),
(5, '水饺', 0), (5, '东北菜', 1);

INSERT INTO `dish` (`merchant_id`, `category_id`, `name`, `price`, `description`, `status`) VALUES
(1, 1, '宫保鸡丁', 18.00, '经典川菜，麻辣鲜香，花生酥脆', 1),
(1, 1, '鱼香肉丝', 16.00, '酸甜微辣，下饭神器', 1),
(1, 2, '麻婆豆腐', 12.00, '麻辣嫩滑，豆腐入味', 1),
(1, 2, '水煮肉片', 22.00, '肉片滑嫩，麻辣过瘾', 1),
(1, 3, '酸辣汤', 8.00, '酸辣开胃，暖胃佳品', 1),
(2, 4, '香辣鸡腿堡套餐', 25.00, '含汉堡+薯条+可乐', 1),
(2, 4, '双层牛肉堡', 28.00, '双层牛肉饼，口感丰富', 1),
(2, 5, '黄金薯条', 8.00, '外酥里嫩，金黄诱人', 1),
(2, 5, '香辣鸡翅', 12.00, '酥脆外皮，鲜嫩多汁', 1),
(2, 6, '可乐', 5.00, '冰爽解渴', 1),
(3, 7, '牛肉拉面', 15.00, '汤鲜面劲，牛肉大块', 1),
(3, 7, '鸡蛋炒面', 12.00, '锅气十足，面条弹牙', 1),
(3, 8, '凉拌黄瓜', 6.00, '清爽解腻', 1),
(4, 9, '满杯百香果', 12.00, '酸甜爽口，果肉丰富', 1),
(4, 10, '珍珠奶茶', 10.00, 'Q弹珍珠，奶香浓郁', 1),
(4, 11, '芒果班戟', 15.00, '芒果鲜甜，班戟软糯', 1),
(5, 12, '猪肉白菜水饺', 15.00, '皮薄馅大，汤汁鲜美', 1),
(5, 12, '三鲜水饺', 18.00, '虾仁鸡蛋韭菜，鲜味十足', 1),
(5, 13, '锅包肉', 28.00, '外酥里嫩，酸甜可口', 1),
(5, 13, '地三鲜', 16.00, '茄子土豆青椒，素菜经典', 1);
