-- ----------------------------
-- Table structure for sys_riding_card
-- ----------------------------
DROP TABLE IF EXISTS `sys_riding_card`;
CREATE TABLE `sys_riding_card` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(100) DEFAULT NULL COMMENT '卡名称',
  `description` varchar(255) DEFAULT NULL COMMENT '描述',
  `tag` varchar(100) DEFAULT NULL COMMENT '标签',
  `price` decimal(10,2) DEFAULT NULL COMMENT '现价',
  `original_price` decimal(10,2) DEFAULT NULL COMMENT '原价',
  `days` int(11) DEFAULT NULL COMMENT '有效天数',
  `sort` int(11) DEFAULT '0' COMMENT '排序',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='骑行卡配置表';

-- ----------------------------
-- Records of sys_riding_card
-- ----------------------------
INSERT INTO `sys_riding_card` VALUES (101, '单车30天卡', '起步只要0.99元', '限时特惠', 0.99, 45.00, 30, 10);
INSERT INTO `sys_riding_card` VALUES (102, '单车7天畅骑卡', '每单60分钟内免费 | 多区域可用', '低至0.98元/天', 6.80, 15.00, 7, 20);

-- ----------------------------
-- Table structure for sys_fault_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_fault_type`;
CREATE TABLE `sys_fault_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL COMMENT '故障名称',
  `icon` varchar(50) DEFAULT NULL COMMENT '图标',
  `sort` int(11) DEFAULT '0' COMMENT '排序',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='故障类型表';

-- ----------------------------
-- Records of sys_fault_type
-- ----------------------------
INSERT INTO `sys_fault_type` VALUES (1, '车篮', 'bag-o', 1);
INSERT INTO `sys_fault_type` VALUES (2, '车把', 'wap-nav', 2);
INSERT INTO `sys_fault_type` VALUES (3, '刹车', 'warn-o', 3);
INSERT INTO `sys_fault_type` VALUES (4, '踏板', 'setting-o', 4);

-- ----------------------------
-- Table structure for sys_repair_record
-- ----------------------------
DROP TABLE IF EXISTS `sys_repair_record`;
CREATE TABLE `sys_repair_record` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `bike_no` varchar(50) DEFAULT NULL COMMENT '车辆编号',
  `fault_ids` varchar(255) DEFAULT NULL COMMENT '故障类型ID集合',
  `photo_url` varchar(500) DEFAULT NULL COMMENT '照片地址',
  `user_id` bigint(20) DEFAULT NULL COMMENT '用户ID',
  `status` char(1) DEFAULT '0' COMMENT '状态(0待处理 1处理中 2已完成)',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='车辆报修记录表';

-- ----------------------------
-- Table structure for sys_shortcut
-- ----------------------------
DROP TABLE IF EXISTS `sys_shortcut`;
CREATE TABLE `sys_shortcut` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) DEFAULT NULL COMMENT '名称',
  `icon` varchar(50) DEFAULT NULL COMMENT '图标',
  `action_url` varchar(200) DEFAULT NULL COMMENT '跳转链接',
  `sort` int(11) DEFAULT '0' COMMENT '排序',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='首页快捷入口表';

-- ----------------------------
-- Records of sys_shortcut
-- ----------------------------
INSERT INTO `sys_shortcut` VALUES (1, '地图找车', 'location-o', '/pages/map/map', 10);
INSERT INTO `sys_shortcut` VALUES (2, '搜停车点', 'flag-o', '/pages/map/parking', 20);

-- ----------------------------
-- Table structure for sys_banner
-- ----------------------------
DROP TABLE IF EXISTS `sys_banner`;
CREATE TABLE `sys_banner` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `title` varchar(100) DEFAULT NULL COMMENT '标题',
  `sub_title` varchar(100) DEFAULT NULL COMMENT '副标题',
  `sub_title_color` varchar(20) DEFAULT NULL COMMENT '副标题颜色',
  `image_url` varchar(500) DEFAULT NULL COMMENT '图片地址',
  `action_url` varchar(200) DEFAULT NULL COMMENT '跳转链接',
  `type` varchar(20) DEFAULT NULL COMMENT '类型(top, bottom, promotion)',
  `btn_text` varchar(20) DEFAULT NULL COMMENT '按钮文字',
  `icon` varchar(50) DEFAULT NULL COMMENT '图标',
  `bg_color` varchar(20) DEFAULT NULL COMMENT '背景色',
  `sort` int(11) DEFAULT '0' COMMENT '排序',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='首页运营位配置表';

-- ----------------------------
-- Records of sys_banner
-- ----------------------------
INSERT INTO `sys_banner` VALUES (1, '2025年度报告', '解锁你的用车关键词', NULL, NULL, '/pages/report/2025', 'bottom', '去查看', 'medal-o', '#FFD54F', 10);
INSERT INTO `sys_banner` VALUES (2, '用车规范早知道', '避免违停费', NULL, NULL, '/pages/guide/rules', 'bottom', '去查看', 'orders-o', '#4FC3F7', 20);
INSERT INTO `sys_banner` VALUES (3, '物流车30天卡起步9.9元', '起步只要9.9元', '#FF5252', NULL, '/pages/package/buy?id=101', 'promotion', '去购买', NULL, NULL, 10);
INSERT INTO `sys_banner` VALUES (4, '物流车7天畅行卡', '低至9.8元/天', '#FF5252', NULL, '/pages/package/buy?id=102', 'promotion', '去购买', NULL, NULL, 20);

-- ----------------------------
-- Table structure for sys_user_card
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_card`;
CREATE TABLE `sys_user_card` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `card_id` bigint(20) NOT NULL COMMENT '骑行卡ID',
  `card_name` varchar(100) DEFAULT NULL COMMENT '卡名称',
  `start_time` datetime DEFAULT NULL COMMENT '生效时间',
  `end_time` datetime DEFAULT NULL COMMENT '失效时间',
  `status` int(1) DEFAULT '1' COMMENT '状态 1:有效 0:失效',
  `create_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户持有卡表';

-- ----------------------------
-- Table structure for sys_user_coupon
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_coupon`;
CREATE TABLE `sys_user_coupon` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `coupon_name` varchar(100) DEFAULT NULL COMMENT '优惠券名称',
  `amount` decimal(10,2) DEFAULT NULL COMMENT '金额',
  `min_spend` decimal(10,2) DEFAULT NULL COMMENT '最低消费',
  `start_time` datetime DEFAULT NULL COMMENT '生效时间',
  `end_time` datetime DEFAULT NULL COMMENT '失效时间',
  `status` int(1) DEFAULT '0' COMMENT '状态 0:未使用 1:已使用 2:已过期',
  `create_time` datetime DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户优惠券表';
