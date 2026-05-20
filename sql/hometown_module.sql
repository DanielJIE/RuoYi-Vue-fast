USE ry_vue;

CREATE TABLE IF NOT EXISTS hometown_category (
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
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家乡好物分类表';

CREATE TABLE IF NOT EXISTS hometown_goods (
  id BIGINT NOT NULL AUTO_INCREMENT COMMENT '好物ID',
  title VARCHAR(100) NOT NULL COMMENT '标题',
  cover VARCHAR(255) DEFAULT NULL COMMENT '封面图',
  images TEXT COMMENT '图片JSON数组',
  category_id BIGINT DEFAULT NULL COMMENT '分类ID',
  price DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '价格',
  condition_level CHAR(1) DEFAULT '1' COMMENT '新鲜程度 1新鲜现带 2保存良好 3少量剩余',
  description VARCHAR(1000) DEFAULT NULL COMMENT '描述',
  negotiable TINYINT(1) DEFAULT 0 COMMENT '是否可议价 0否1是',
  contact_phone VARCHAR(20) DEFAULT NULL COMMENT '联系电话',
  pickup_type CHAR(1) DEFAULT '1' COMMENT '取货方式 1小区自提 2小区内约地点 3电话协商',
  origin_place VARCHAR(100) DEFAULT NULL COMMENT '来源地',
  home_note VARCHAR(255) DEFAULT NULL COMMENT '家乡说明',
  community_id BIGINT NOT NULL COMMENT '小区ID',
  building_no VARCHAR(30) DEFAULT NULL COMMENT '楼栋号',
  publisher_id BIGINT NOT NULL COMMENT '发布人用户ID',
  publisher_name VARCHAR(50) DEFAULT NULL COMMENT '发布人姓名',
  publish_time DATETIME DEFAULT NULL COMMENT '发布时间',
  status CHAR(1) DEFAULT '1' COMMENT '状态 0草稿 1在售中 2已下架 3已售完',
  view_count INT DEFAULT 0 COMMENT '浏览次数',
  del_flag CHAR(1) DEFAULT '0' COMMENT '删除标记 0存在 2删除',
  create_by VARCHAR(64) DEFAULT '' COMMENT '创建者',
  create_time DATETIME DEFAULT NULL COMMENT '创建时间',
  update_by VARCHAR(64) DEFAULT '' COMMENT '更新者',
  update_time DATETIME DEFAULT NULL COMMENT '更新时间',
  remark VARCHAR(500) DEFAULT NULL COMMENT '备注',
  PRIMARY KEY (id),
  KEY idx_hometown_goods_community_status (community_id, status),
  KEY idx_hometown_goods_publisher (publisher_id),
  KEY idx_hometown_goods_category (category_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='家乡好物商品表';

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '土鸡蛋', 1, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '土鸡蛋' AND del_flag = '0');

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '新鲜蔬菜', 2, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '新鲜蔬菜' AND del_flag = '0');

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '时令水果', 3, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '时令水果' AND del_flag = '0');

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '腊味干货', 4, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '腊味干货' AND del_flag = '0');

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '蜂蜜杂粮', 5, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '蜂蜜杂粮' AND del_flag = '0');

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '家乡特产', 6, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '家乡特产' AND del_flag = '0');

INSERT INTO hometown_category (name, sort_order, status, del_flag, create_by, create_time)
SELECT '其他好物', 7, '0', '0', 'admin', NOW()
FROM dual
WHERE NOT EXISTS (SELECT 1 FROM hometown_category WHERE name = '其他好物' AND del_flag = '0');
