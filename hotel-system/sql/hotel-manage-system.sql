/*
 Navicat Premium Data Transfer

 Source Server         : 47.122.119.121
 Source Server Type    : MySQL
 Source Server Version : 80040
 Source Host           : 47.122.119.121:3306
 Source Schema         : hotel-manage-system

 Target Server Type    : MySQL
 Target Server Version : 80040
 File Encoding         : 65001

 Date: 08/04/2025 23:40:47
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '用户名称',
  `password` varchar(25) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '密码',
  `nickname` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '昵称',
  `avatar_url` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '头像',
  `tel` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '手机号',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `status` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `type_code` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `hotel_id` int DEFAULT NULL COMMENT '关联酒店',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of admin
-- ----------------------------
BEGIN;
INSERT INTO `admin` (`id`, `username`, `password`, `nickname`, `avatar_url`, `tel`, `email`, `status`, `create_time`, `type_code`, `hotel_id`) VALUES (1, 'admin', '123456', '管理员', 'http://localhost:1000/file/1f0ba91863d2e9357435a59d8637ad66.jpg', '123456', '123456@qq.com', '启用', '2024-12-07 17:29:35', 'ADMIN', NULL);
INSERT INTO `admin` (`id`, `username`, `password`, `nickname`, `avatar_url`, `tel`, `email`, `status`, `create_time`, `type_code`, `hotel_id`) VALUES (12, 'admin2', '123456', '前台', 'http://localhost:1000/file/2db0d0366557cd0adf5769bd61637384.jpg', '3131', '3131', '启用', '2025-03-09 21:07:46', 'FRONT_DESK', 1);
INSERT INTO `admin` (`id`, `username`, `password`, `nickname`, `avatar_url`, `tel`, `email`, `status`, `create_time`, `type_code`, `hotel_id`) VALUES (13, 'admin3', '123456', '服务员', 'http://localhost:1000/file/1f65835f274a2a7f7236031016a83bb2.jpg', '123123131', '1212121', '启用', '2025-03-09 21:07:55', 'STAFF', 1);
COMMIT;

-- ----------------------------
-- Table structure for clean_request
-- ----------------------------
DROP TABLE IF EXISTS `clean_request`;
CREATE TABLE `clean_request` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `requester_id` int DEFAULT NULL COMMENT '申请人',
  `relevance_id` int NOT NULL COMMENT '关联id',
  `title` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `content` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '描述',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '类型',
  `urgency_level` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '紧急程度',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='清理申请';

-- ----------------------------
-- Records of clean_request
-- ----------------------------
BEGIN;
INSERT INTO `clean_request` (`id`, `hotel_id`, `requester_id`, `relevance_id`, `title`, `content`, `type`, `urgency_level`, `status`, `create_time`) VALUES (1, 1, NULL, 1, '测试', '<p>测试测试测试</p>', '清理', '紧急', '已完成', '2025-03-12 21:29:59');
COMMIT;

-- ----------------------------
-- Table structure for hotel
-- ----------------------------
DROP TABLE IF EXISTS `hotel`;
CREATE TABLE `hotel` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '酒店名',
  `address` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '地址',
  `phone` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '电话',
  `image` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '酒店图片',
  `detail` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '描述',
  `tab` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标签',
  `decoration_time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '装修时间',
  `type_code` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '类型',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='酒店信息表';

-- ----------------------------
-- Records of hotel
-- ----------------------------
BEGIN;
INSERT INTO `hotel` (`id`, `name`, `address`, `phone`, `image`, `detail`, `tab`, `decoration_time`, `type_code`, `create_time`) VALUES (1, '测试酒店1', '测试酒店1地址', '151551515', 'http://localhost:8088/file/f48c470b94723395902ea9dc3200161a.webp', '测试酒店1描述', '近地铁', '2024', '经济型', '2025-03-09 13:09:59');
INSERT INTO `hotel` (`id`, `name`, `address`, `phone`, `image`, `detail`, `tab`, `decoration_time`, `type_code`, `create_time`) VALUES (2, '测试酒店2', '测试酒店2地址', '1213414141', 'http://localhost:8088/file/b564468b00a23b03f80533f0786462dc.webp', '测试酒店2描述', '近市中心', '2023', '高档酒店', '2025-03-09 13:27:00');
INSERT INTO `hotel` (`id`, `name`, `address`, `phone`, `image`, `detail`, `tab`, `decoration_time`, `type_code`, `create_time`) VALUES (3, '测试酒店3', '测试酒店3测试酒店3', '1414', 'http://localhost:1000/file/f48c470b94723395902ea9dc3200161a.webp', '测试酒店3测试酒店3', '测试', '2025', '经济型', '2025-03-12 22:08:10');
COMMIT;

-- ----------------------------
-- Table structure for notice
-- ----------------------------
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `user_id` int DEFAULT NULL COMMENT '用户id',
  `title` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `content` text CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci COMMENT '内容',
  `is_published` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '是否发布',
  `type_code` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '通知类型',
  `is_read` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '是否已读',
  `publish_time` date DEFAULT NULL COMMENT '发布时间',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='系统通知';

-- ----------------------------
-- Records of notice
-- ----------------------------
BEGIN;
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (1, 1, 1, '测试公告1', NULL, '已发布', '系统公告', NULL, NULL, '2025-03-09 14:53:39');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (2, 1, 1, '测试公告1', NULL, '已发布', '系统公告', NULL, '2025-03-09', '2025-03-09 14:53:53');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (3, 1, NULL, '测试', NULL, '未发布', '活动公告', NULL, NULL, '2025-03-09 14:54:27');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (4, 1, 1, '测试', NULL, '已发布', '优惠活动', NULL, '2025-03-09', '2025-03-09 14:59:33');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (5, 1, 1, '测试测试测试', NULL, '已发布', '活动公告', NULL, '2025-03-09', '2025-03-09 15:00:58');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (6, 1, 1, '测试测试测试', NULL, '已发布', '活动公告', NULL, '2025-03-09', '2025-03-09 15:00:58');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (7, 1, 1, '测试测试测试', NULL, '已发布', '活动公告', NULL, '2025-03-09', '2025-03-09 15:01:03');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (8, 1, 1, 'contentcontentcontentcontent', '<p>contentcontentcontentcontent</p>', '已发布', '系统公告', NULL, '2025-03-09', '2025-03-09 15:01:11');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (9, 1, 12, '测试前台通知', '<p>1测试前台通知内容</p>', '已发布', '系统公告', NULL, NULL, '2025-03-13 00:37:26');
INSERT INTO `notice` (`id`, `hotel_id`, `user_id`, `title`, `content`, `is_published`, `type_code`, `is_read`, `publish_time`, `create_time`) VALUES (10, 1, 12, '测试1', '<p>1121</p>', '已发布', '系统公告', NULL, NULL, '2025-04-08 23:29:34');
COMMIT;

-- ----------------------------
-- Table structure for order_info
-- ----------------------------
DROP TABLE IF EXISTS `order_info`;
CREATE TABLE `order_info` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `user_id` int NOT NULL COMMENT '用户id',
  `room_type_id` int NOT NULL COMMENT '房型ID',
  `room_id` int DEFAULT NULL COMMENT '实际入住房间ID',
  `check_in_date` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '入住日期',
  `check_out_date` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '退房日期',
  `total_amount` decimal(10,2) NOT NULL COMMENT '总金额',
  `status` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '状态',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `type_code` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=31 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='订单表';

-- ----------------------------
-- Records of order_info
-- ----------------------------
BEGIN;
INSERT INTO `order_info` (`id`, `hotel_id`, `user_id`, `room_type_id`, `room_id`, `check_in_date`, `check_out_date`, `total_amount`, `status`, `create_time`, `type_code`) VALUES (26, 1, 2, 3, NULL, '2025-03-13', '2025-03-15', 798.00, '已结算', '2025-03-13 01:20:32', '预定');
INSERT INTO `order_info` (`id`, `hotel_id`, `user_id`, `room_type_id`, `room_id`, `check_in_date`, `check_out_date`, `total_amount`, `status`, `create_time`, `type_code`) VALUES (27, 1, 2, 4, 5, '2025-03-12', '2025-03-13', 0.00, '已结算', '2025-03-13 01:34:10', NULL);
INSERT INTO `order_info` (`id`, `hotel_id`, `user_id`, `room_type_id`, `room_id`, `check_in_date`, `check_out_date`, `total_amount`, `status`, `create_time`, `type_code`) VALUES (28, 1, 2, 4, 5, '2025-03-12', '2025-03-13', 0.00, '已退款', '2025-03-13 01:42:01', NULL);
INSERT INTO `order_info` (`id`, `hotel_id`, `user_id`, `room_type_id`, `room_id`, `check_in_date`, `check_out_date`, `total_amount`, `status`, `create_time`, `type_code`) VALUES (29, 1, 2, 3, NULL, '2025-03-12', '2025-03-13', 399.00, '已结算', '2025-03-13 01:44:13', '预定');
INSERT INTO `order_info` (`id`, `hotel_id`, `user_id`, `room_type_id`, `room_id`, `check_in_date`, `check_out_date`, `total_amount`, `status`, `create_time`, `type_code`) VALUES (30, 1, 2, 3, NULL, '2025-03-14', '2025-03-15', 399.00, '待确认', '2025-03-13 02:24:15', '预定');
COMMIT;

-- ----------------------------
-- Table structure for payment
-- ----------------------------
DROP TABLE IF EXISTS `payment`;
CREATE TABLE `payment` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_id` int NOT NULL COMMENT '订单id',
  `amount` decimal(10,2) NOT NULL COMMENT '支付金额',
  `pay_method` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '支付方式',
  `transaction_id` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '交易流水',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '支付时间',
  `hotel_id` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='支付记录表';

-- ----------------------------
-- Records of payment
-- ----------------------------
BEGIN;
INSERT INTO `payment` (`id`, `order_id`, `amount`, `pay_method`, `transaction_id`, `create_time`, `hotel_id`) VALUES (19, 26, 798.00, '余额', 'a90a781c-c9a8-474a-b6b9-804fee5c0b0c', '2025-03-13 01:20:32', 1);
INSERT INTO `payment` (`id`, `order_id`, `amount`, `pay_method`, `transaction_id`, `create_time`, `hotel_id`) VALUES (20, 27, 0.00, '现金', '386e9b2a-21be-4b10-8db7-d52c0c104416', '2025-03-13 01:34:10', NULL);
INSERT INTO `payment` (`id`, `order_id`, `amount`, `pay_method`, `transaction_id`, `create_time`, `hotel_id`) VALUES (21, 28, 0.00, '现金', '36ea384c-5e66-406a-876d-385cc6ca33c3', '2025-03-13 01:42:02', NULL);
INSERT INTO `payment` (`id`, `order_id`, `amount`, `pay_method`, `transaction_id`, `create_time`, `hotel_id`) VALUES (22, 29, 399.00, '余额', '2baeef9f-d0f5-4e68-8d3f-b4e2812e5e4d', '2025-03-13 01:44:13', NULL);
INSERT INTO `payment` (`id`, `order_id`, `amount`, `pay_method`, `transaction_id`, `create_time`, `hotel_id`) VALUES (23, 30, 399.00, '余额', '5e74e2f9-bb43-4d5b-8b2a-5e7b8de214e1', '2025-03-13 02:24:15', NULL);
COMMIT;

-- ----------------------------
-- Table structure for refund
-- ----------------------------
DROP TABLE IF EXISTS `refund`;
CREATE TABLE `refund` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `order_id` int NOT NULL COMMENT '订单id',
  `amount` decimal(10,2) DEFAULT NULL COMMENT '退款金额',
  `reason` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '退款原因',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '状态',
  `processed_by` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '处理人',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '处理时间',
  `hotel_id` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='退款记录表';

-- ----------------------------
-- Records of refund
-- ----------------------------
BEGIN;
INSERT INTO `refund` (`id`, `order_id`, `amount`, `reason`, `status`, `processed_by`, `create_time`, `hotel_id`) VALUES (12, 28, 0.00, '退款处理', '已退款', 'admin2', '2025-03-13 01:47:07', NULL);
COMMIT;

-- ----------------------------
-- Table structure for repair
-- ----------------------------
DROP TABLE IF EXISTS `repair`;
CREATE TABLE `repair` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `requester_id` int DEFAULT NULL COMMENT '申请人',
  `relevance_id` int NOT NULL COMMENT '关联房间id',
  `title` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '标题',
  `content` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '描述',
  `type` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '类型',
  `urgency_level` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '紧急程度',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '状态',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='维修申请';

-- ----------------------------
-- Records of repair
-- ----------------------------
BEGIN;
INSERT INTO `repair` (`id`, `hotel_id`, `requester_id`, `relevance_id`, `title`, `content`, `type`, `urgency_level`, `status`, `create_time`) VALUES (1, 1, 1, 1, '管道坏了', '<p>管道坏了管道坏了管道坏了</p>', '管道维修', '紧急', '已完成', '2025-03-09 16:34:52');
COMMIT;

-- ----------------------------
-- Table structure for room
-- ----------------------------
DROP TABLE IF EXISTS `room`;
CREATE TABLE `room` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `association_id` int NOT NULL COMMENT '关联房型id',
  `room_code` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '房间号',
  `status` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '状态',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='房间表';

-- ----------------------------
-- Records of room
-- ----------------------------
BEGIN;
INSERT INTO `room` (`id`, `hotel_id`, `association_id`, `room_code`, `status`, `create_time`) VALUES (1, 1, 1, '101', '空闲', '2025-03-09 13:47:57');
INSERT INTO `room` (`id`, `hotel_id`, `association_id`, `room_code`, `status`, `create_time`) VALUES (2, 2, 2, '202', '空闲', '2025-03-09 13:57:38');
INSERT INTO `room` (`id`, `hotel_id`, `association_id`, `room_code`, `status`, `create_time`) VALUES (3, 2, 2, '202', '空闲', '2025-03-09 13:57:38');
INSERT INTO `room` (`id`, `hotel_id`, `association_id`, `room_code`, `status`, `create_time`) VALUES (4, 1, 1, '222', '空闲', '2025-03-13 00:35:25');
INSERT INTO `room` (`id`, `hotel_id`, `association_id`, `room_code`, `status`, `create_time`) VALUES (5, 1, 4, '1022', '空闲', '2025-03-13 00:53:58');
INSERT INTO `room` (`id`, `hotel_id`, `association_id`, `room_code`, `status`, `create_time`) VALUES (6, 1, 1, '111', '空闲', '2025-04-08 23:28:15');
COMMIT;

-- ----------------------------
-- Table structure for room_prices
-- ----------------------------
DROP TABLE IF EXISTS `room_prices`;
CREATE TABLE `room_prices` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `type_id` int NOT NULL COMMENT '房型id',
  `price` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '当日价格',
  `time_str` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `update_time` timestamp NULL DEFAULT NULL COMMENT '修改时间',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `hotel_id` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='动态房价表';

-- ----------------------------
-- Records of room_prices
-- ----------------------------
BEGIN;
INSERT INTO `room_prices` (`id`, `type_id`, `price`, `time_str`, `update_time`, `create_time`, `hotel_id`) VALUES (1, 2, '1099', '2025-03-01', NULL, '2025-03-09 14:26:25', 1);
INSERT INTO `room_prices` (`id`, `type_id`, `price`, `time_str`, `update_time`, `create_time`, `hotel_id`) VALUES (2, 1, '1199', '2025-03-12', NULL, '2025-03-12 17:35:33', 2);
INSERT INTO `room_prices` (`id`, `type_id`, `price`, `time_str`, `update_time`, `create_time`, `hotel_id`) VALUES (3, 2, '1099', '2025-03-14', NULL, '2025-03-12 22:45:34', 1);
COMMIT;

-- ----------------------------
-- Table structure for room_type
-- ----------------------------
DROP TABLE IF EXISTS `room_type`;
CREATE TABLE `room_type` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `price` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '价格',
  `bed_type` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '床型',
  `area` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '面积',
  `max_occupancy` int NOT NULL COMMENT '最大入住人数',
  `is_window` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '是否有窗',
  `image` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `hotel_id` int DEFAULT NULL,
  `base_price` decimal(10,2) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='房型表';

-- ----------------------------
-- Records of room_type
-- ----------------------------
BEGIN;
INSERT INTO `room_type` (`id`, `name`, `price`, `bed_type`, `area`, `max_occupancy`, `is_window`, `image`, `hotel_id`, `base_price`) VALUES (1, '单人间', '99', '单人1.5m床', '15', 1, '有', 'http://localhost:8088/file/f48c470b94723395902ea9dc3200161a.webp', 1, NULL);
INSERT INTO `room_type` (`id`, `name`, `price`, `bed_type`, `area`, `max_occupancy`, `is_window`, `image`, `hotel_id`, `base_price`) VALUES (2, '双人间', '199', '双床（1.5m）', '30', 2, '有', 'http://localhost:8088/file/f48c470b94723395902ea9dc3200161a.webp', 2, NULL);
INSERT INTO `room_type` (`id`, `name`, `price`, `bed_type`, `area`, `max_occupancy`, `is_window`, `image`, `hotel_id`, `base_price`) VALUES (3, '家庭套房', '399', '两大床（1.8m）、一小床（1.5m）', '60', 5, '有', 'http://localhost:8088/file/f48c470b94723395902ea9dc3200161a.webp', 1, NULL);
INSERT INTO `room_type` (`id`, `name`, `price`, `bed_type`, `area`, `max_occupancy`, `is_window`, `image`, `hotel_id`, `base_price`) VALUES (4, '测试房间1111', '166', '1', '10', 1, 'true', 'http://localhost:1000/file/f48c470b94723395902ea9dc3200161a.webp', 1, NULL);
COMMIT;

-- ----------------------------
-- Table structure for stay_history
-- ----------------------------
DROP TABLE IF EXISTS `stay_history`;
CREATE TABLE `stay_history` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `user_id` int NOT NULL COMMENT '用户id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `room_id` int NOT NULL COMMENT '房间id',
  `checkin_time` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '入住时间',
  `checkout_time` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '退房时间',
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pay_id` int DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='入住历史记录';

-- ----------------------------
-- Records of stay_history
-- ----------------------------
BEGIN;
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (1, 1, 2, 2, '2025-03-11', '2025-03-12', '已结算', 1);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (2, 1, 2, 2, '2025-03-11', '2025-03-12', '已结算', 5);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (3, 1, 2, 2, '2025-03-11', '2025-03-12', '已结算', 6);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (4, 1, 2, 2, '2025-03-11', '2025-03-12', '已退款', 7);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (5, 1, 2, 3, '2025-03-11', '2025-03-12', '已退款', 8);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (6, 1, 2, 3, '2025-03-11', '2025-03-12', '已退款', 9);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (7, 1, 2, 2, '2025-03-11', '2025-03-11', '已退款', 10);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (8, 1, 1, 1, '2025-03-12', '2025-03-13', '已结算', 8);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (9, 1, 2, 3, '2025-03-11', '2025-03-11', '已结算', 8);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (10, 1, 2, 2, '2025-03-11', '2025-03-11', '已退款', 11);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (11, 1, 2, 2, '2025-03-11', '2025-03-11', '已退款', 12);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (12, 1, 2, 3, '2025-03-11', '2025-03-11', '已结算', 13);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (13, 1, 2, 2, '2025-03-11', '2025-03-11', '已退款', 9);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (14, 1, 2, 3, '2025-03-11', '2025-03-12', '已退款', 14);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (15, 2, 2, 3, '2025-03-12', '2025-03-13', '已结算', 17);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (16, 2, 1, 1, '2025-03-13', '2025-03-14', '已结算', 18);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (17, 2, 1, 5, '2025-03-13', '2025-03-14', '已结算', 19);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (18, 2, 1, 5, '2025-03-12', '2025-03-13', '已结算', 20);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (19, 2, 1, 5, '2025-03-12', '2025-03-13', '已退款', 21);
INSERT INTO `stay_history` (`id`, `user_id`, `hotel_id`, `room_id`, `checkin_time`, `checkout_time`, `status`, `pay_id`) VALUES (20, 2, 1, 1, '2025-03-13', '2025-03-14', '已结算', 22);
COMMIT;

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `username` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '用户名',
  `nickname` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '昵称',
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '密码',
  `avatar_url` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '头像',
  `phone` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT ' 电话',
  `email` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '邮箱',
  `balance` decimal(10,2) DEFAULT '0.00' COMMENT '余额',
  `status` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '状态',
  `create_time` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `id_type` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_card` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `id_name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='用户表';

-- ----------------------------
-- Records of user
-- ----------------------------
BEGIN;
INSERT INTO `user` (`id`, `username`, `nickname`, `password`, `avatar_url`, `phone`, `email`, `balance`, `status`, `create_time`, `id_type`, `id_card`, `id_name`) VALUES (1, 'user', 'user', '123456', 'http://localhost:1000/file/ee7315ff69442129c5f079c8feb84d0c.JPG', NULL, NULL, 10001.00, '启用', '2025-03-10 23:26:07', '身份证', '222222', 'user');
INSERT INTO `user` (`id`, `username`, `nickname`, `password`, `avatar_url`, `phone`, `email`, `balance`, `status`, `create_time`, `id_type`, `id_card`, `id_name`) VALUES (2, 'user1', 'user1', '123456', 'http://localhost:1000/file/b564468b00a23b03f80533f0786462dc.png', '21121', NULL, 4812.00, '启用', '2025-03-12 00:41:08', '护照', '2121', 'user1');
COMMIT;

-- ----------------------------
-- Table structure for visitor
-- ----------------------------
DROP TABLE IF EXISTS `visitor`;
CREATE TABLE `visitor` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT 'id',
  `hotel_id` int NOT NULL COMMENT '酒店id',
  `name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '姓名',
  `id_card` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '身份证',
  `phone` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `room_id` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '访问房间',
  `visit_time` timestamp NOT NULL COMMENT '到访时间',
  `leave_time` timestamp NOT NULL COMMENT '离开时间',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '登记时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='访客登记表';

-- ----------------------------
-- Records of visitor
-- ----------------------------
BEGIN;
INSERT INTO `visitor` (`id`, `hotel_id`, `name`, `id_card`, `phone`, `room_id`, `visit_time`, `leave_time`, `create_time`) VALUES (1, 1, '测试', '414141', '12414141', '1', '2025-03-10 11:00:00', '2025-03-09 03:00:00', '2025-03-09 16:02:57');
COMMIT;

SET FOREIGN_KEY_CHECKS = 1;
