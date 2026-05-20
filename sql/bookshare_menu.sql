USE ry_vue;

DELETE FROM sys_role_menu
WHERE menu_id IN (
  SELECT menu_id FROM sys_menu WHERE perms IN (
    'book:share:list',
    'book:share:query',
    'book:share:add',
    'book:share:edit',
    'book:share:remove',
    'book:borrow:list',
    'book:borrow:query',
    'book:borrow:edit'
  )
  OR menu_name IN ('图书共享', '图书管理', '借阅记录')
);

DELETE FROM sys_menu
WHERE perms IN (
  'book:share:list',
  'book:share:query',
  'book:share:add',
  'book:share:edit',
  'book:share:remove',
  'book:borrow:list',
  'book:borrow:query',
  'book:borrow:edit'
)
OR menu_name IN ('图书共享', '图书管理', '借阅记录');

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('图书共享', 0, 8, 'bookshare', NULL, '', '', 1, 0, 'M', '0', '0', '', 'guide', 'admin', sysdate(), '图书共享目录');

SET @root_menu_id := LAST_INSERT_ID();

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('图书管理', @root_menu_id, 1, 'book', 'bookshare/book/index', '', '', 1, 0, 'C', '0', '0', 'book:share:list', 'form', 'admin', sysdate(), '图书共享管理页'),
('借阅记录', @root_menu_id, 2, 'borrow', 'bookshare/borrow/index', '', '', 1, 0, 'C', '0', '0', 'book:borrow:list', 'tree-table', 'admin', sysdate(), '图书借阅记录页');

SET @book_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @root_menu_id AND menu_name = '图书管理' ORDER BY menu_id DESC LIMIT 1);
SET @borrow_menu_id := (SELECT menu_id FROM sys_menu WHERE parent_id = @root_menu_id AND menu_name = '借阅记录' ORDER BY menu_id DESC LIMIT 1);

INSERT INTO sys_menu
(menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
VALUES
('图书查询', @book_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'book:share:query', '#', 'admin', sysdate(), ''),
('图书新增', @book_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'book:share:add', '#', 'admin', sysdate(), ''),
('图书修改', @book_menu_id, 3, '#', '', '', '', 1, 0, 'F', '0', '0', 'book:share:edit', '#', 'admin', sysdate(), ''),
('图书删除', @book_menu_id, 4, '#', '', '', '', 1, 0, 'F', '0', '0', 'book:share:remove', '#', 'admin', sysdate(), ''),
('借阅查询', @borrow_menu_id, 1, '#', '', '', '', 1, 0, 'F', '0', '0', 'book:borrow:query', '#', 'admin', sysdate(), ''),
('借阅修改', @borrow_menu_id, 2, '#', '', '', '', 1, 0, 'F', '0', '0', 'book:borrow:edit', '#', 'admin', sysdate(), '');

INSERT INTO sys_role_menu (role_id, menu_id)
SELECT 1, menu_id
FROM sys_menu
WHERE menu_name IN ('图书共享', '图书管理', '借阅记录', '图书查询', '图书新增', '图书修改', '图书删除', '借阅查询', '借阅修改');
