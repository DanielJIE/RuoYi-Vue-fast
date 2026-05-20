USE ry_vue;

DELETE FROM sys_role_menu
WHERE menu_id IN (
  SELECT menu_id FROM sys_menu WHERE perms IN (
    'market:goods:list',
    'market:goods:query',
    'market:goods:add',
    'market:goods:edit',
    'market:goods:remove',
    'market:category:list',
    'market:category:query',
    'market:category:add',
    'market:category:edit',
    'market:category:remove'
  )
  OR menu_name IN ('跳蚤市场', '商品管理', '分类管理')
);

DELETE FROM sys_menu
WHERE perms IN (
  'market:goods:list',
  'market:goods:query',
  'market:goods:add',
  'market:goods:edit',
  'market:goods:remove',
  'market:category:list',
  'market:category:query',
  'market:category:add',
  'market:category:edit',
  'market:category:remove'
)
OR menu_name IN ('跳蚤市场', '商品管理', '分类管理');

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('跳蚤市场', 0, 9, 'market', NULL, '', '', 1, 0, 'M', '0', '0', '', 'shopping', 'admin', sysdate(), '跳蚤市场目录');

SET @market_root_id := LAST_INSERT_ID();

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('商品管理', @market_root_id, 1, 'goods', 'market/goods/index', '', '', 1, 0, 'C', '0', '0', 'market:goods:list', 'example', 'admin', sysdate(), '跳蚤商品管理'),
('分类管理', @market_root_id, 2, 'category', 'market/category/index', '', '', 1, 0, 'C', '0', '0', 'market:category:list', 'tree-table', 'admin', sysdate(), '跳蚤分类管理');

SET @market_goods_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @market_root_id AND menu_name = '商品管理' ORDER BY menu_id DESC LIMIT 1);
SET @market_category_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @market_root_id AND menu_name = '分类管理' ORDER BY menu_id DESC LIMIT 1);

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('商品查询', @market_goods_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:goods:query', '#', 'admin', sysdate(), ''),
('商品新增', @market_goods_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:goods:add', '#', 'admin', sysdate(), ''),
('商品修改', @market_goods_menu_id, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:goods:edit', '#', 'admin', sysdate(), ''),
('商品删除', @market_goods_menu_id, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:goods:remove', '#', 'admin', sysdate(), ''),
('分类查询', @market_category_menu_id, 0, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:category:query', '#', 'admin', sysdate(), ''),
('分类新增', @market_category_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:category:add', '#', 'admin', sysdate(), ''),
('分类修改', @market_category_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:category:edit', '#', 'admin', sysdate(), ''),
('分类删除', @market_category_menu_id, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'market:category:remove', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, menu_id
FROM sys_menu
WHERE menu_name IN ('跳蚤市场', '商品管理', '分类管理', '商品查询', '商品新增', '商品修改', '商品删除', '分类查询', '分类新增', '分类修改', '分类删除');
