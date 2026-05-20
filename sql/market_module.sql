USE ry_vue;

CREATE TABLE IF NOT EXISTS market_category (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '分类ID',
  name VARCHAR(50) NOT NULL COMMENT '分类名称',
  icon VARCHAR(255) DEFAULT NULL COMMENT '分类图标',
  sort_order INT DEFAULT 0 COMMENT '排序',
  status CHAR(1) DEFAULT '0' COMMENT '状态 0正常 1停用',
  del_flag CHAR(1) DEFAULT '0' COMMENT '删除标记 0存在 2删除',
  create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
  create_time DATETIME DEFAULT NULL COMMENT '创建时间',
  update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
  update_time DATETIME DEFAULT NULL COMMENT '更新时间',
  remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跳蚤市场分类表';

CREATE TABLE IF NOT EXISTS market_goods (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '商品ID',
  title VARCHAR(100) NOT NULL COMMENT '商品标题',
  cover VARCHAR(255) DEFAULT NULL COMMENT '封面图',
  images TEXT COMMENT '商品图片JSON数组',
  category_id BIGINT DEFAULT NULL COMMENT '分类ID',
  price DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '价格',
  condition_level CHAR(1) DEFAULT '2' COMMENT '成色等级 1几乎全新 2轻微使用痕迹 3明显使用痕迹',
  description VARCHAR(1000) DEFAULT NULL COMMENT '商品描述',
  exchangeable TINYINT(1) DEFAULT 0 COMMENT '是否可置换 0否1是',
  contact_phone VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  pickup_type CHAR(1) DEFAULT '1' COMMENT '取货方式 1自提 2小区内约定地点 3协商',
  community_id BIGINT NOT NULL COMMENT '小区ID',
  building_no VARCHAR(30) DEFAULT NULL COMMENT '楼栋号',
  publisher_id BIGINT NOT NULL COMMENT '发布人用户ID',
  publisher_name VARCHAR(50) DEFAULT NULL COMMENT '发布人姓名',
  publish_time DATETIME DEFAULT NULL COMMENT '发布时间',
  status CHAR(1) DEFAULT '1' COMMENT '状态 0草稿 1上架中 2已下架 3已售出',
  view_count INT DEFAULT 0 COMMENT '浏览次数',
  del_flag CHAR(1) DEFAULT '0' COMMENT '删除标记 0存在 2删除',
  create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
  create_time DATETIME DEFAULT NULL COMMENT '创建时间',
  update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
  update_time DATETIME DEFAULT NULL COMMENT '更新时间',
  remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (id),
  KEY idx_market_goods_community_status (community_id, status),
  KEY idx_market_goods_publisher (publisher_id),
  KEY idx_market_goods_category (category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='跳蚤市场商品表';

INSERT INTO market_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '图书文具', 1, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM market_category WHERE name = '图书文具' AND del_flag = '0');

INSERT INTO market_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '母婴玩具', 2, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM market_category WHERE name = '母婴玩具' AND del_flag = '0');

INSERT INTO market_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '家居日用', 3, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM market_category WHERE name = '家居日用' AND del_flag = '0');

INSERT INTO market_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '闲置电器', 4, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM market_category WHERE name = '闲置电器' AND del_flag = '0');

INSERT INTO market_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '服饰鞋包', 5, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM market_category WHERE name = '服饰鞋包' AND del_flag = '0');

INSERT INTO market_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '其他闲置', 6, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM market_category WHERE name = '其他闲置' AND del_flag = '0');
