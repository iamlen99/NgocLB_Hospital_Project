-- 1. Tạo user trong bảng users
INSERT INTO users (username, password, status)
VALUES ('admin1', '$2a$12$4yxr5Rwd6GgOFsJcx1aVjOu6dIySbh9PkIkJIICG1Bex2P3x8dnhS', true);

-- 2. Tạo role/authority cho user
INSERT INTO user_role (user_id, role_id)
VALUES ('2', '1');

-- 3. (Tuỳ chọn) Kiểm tra lại dữ liệu
SELECT * FROM users WHERE username = 'admin1';
SELECT * FROM user_role WHERE user_id = '2';


