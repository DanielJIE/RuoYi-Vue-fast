USE ry_vue;

DELETE FROM sys_role_menu
WHERE menu_id IN (
  SELECT menu_id FROM sys_menu WHERE perms IN (
    'hometown:goods:list',
    'hometown:goods:query',
    'hometown:goods:add',
    'hometown:goods:edit',
    'hometown:goods:remove',
    'hometown:category:list',
    'hometown:category:query',
    'hometown:category:add',
    'hometown:category:edit',
    'hometown:category:remove'
  )
  OR menu_name IN ('家乡好物', '好物管理', '分类管理')
);

DELETE FROM sys_menu
WHERE perms IN (
  'hometown:goods:list',
  'hometown:goods:query',
  'hometown:goods:add',
  'hometown:goods:edit',
  'hometown:goods:remove',
  'hometown:category:list',
  'hometown:category:query',
  'hometown:category:add',
  'hometown:category:edit',
  'hometown:category:remove'
)
OR menu_name IN ('家乡好物', '好物管理', '分类管理');

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('家乡好物', 0, 10, 'hometown', NULL, '', '', 1, 0, 'M', '0', '0', '', 'peoples', 'admin', sysdate(), '家乡好物目录');

SET @hometown_root_id := LAST_INSERT_ID();

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('好物管理', @hometown_root_id, 1, 'goods', 'hometown/goods/index', '', '', 1, 0, 'C', '0', '0', 'hometown:goods:list', 'shopping', 'admin', sysdate(), '家乡好物管理'),
('分类管理', @hometown_root_id, 2, 'category', 'hometown/category/index', '', '', 1, 0, 'C', '0', '0', 'hometown:category:list', 'tree-table', 'admin', sysdate(), '家乡好物分类管理');

SET @hometown_goods_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @hometown_root_id AND menu_name = '好物管理' ORDER BY menu_id DESC LIMIT 1);
SET @hometown_category_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @hometown_root_id AND menu_name = '分类管理' ORDER BY menu_id DESC LIMIT 1);

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('好物查询', @hometown_goods_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:goods:query', '#', 'admin', sysdate(), ''),
('好物新增', @hometown_goods_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:goods:add', '#', 'admin', sysdate(), ''),
('好物修改', @hometown_goods_menu_id, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:goods:edit', '#', 'admin', sysdate(), ''),
('好物删除', @hometown_goods_menu_id, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:goods:remove', '#', 'admin', sysdate(), ''),
('分类查询', @hometown_category_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:category:query', '#', 'admin', sysdate(), ''),
('分类新增', @hometown_category_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:category:add', '#', 'admin', sysdate(), ''),
('分类修改', @hometown_category_menu_id, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:category:edit', '#', 'admin', sysdate(), ''),
('分类删除', @hometown_category_menu_id, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'hometown:category:remove', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, sys_menu.menu_id
FROM sys_menu
WHERE menu_name IN ('家乡好物', '好物管理', '分类管理', '好物查询', '好物新增', '好物修改', '好物删除', '分类查询', '分类新增', '分类修改', '分类删除')
AND NOT EXISTS (
  SELECT 1 FROM sys_role_menu sr WHERE sr.role_id = 1 AND sr.menu_id = sys_menu.menu_id
);
