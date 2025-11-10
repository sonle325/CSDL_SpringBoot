-- ======================
-- 1. ROLES (Vai trò)
-- ======================
INSERT INTO roles (role_id, name) VALUES
('R1', 'Admin'),
('R2', 'Manager'),
('R3', 'Member')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- ======================
-- 2. USERS (Người dùng)
-- ======================
-- Password: 1234 (MD5: 81dc9bdb52d04dc20036dbd8313ed055)
INSERT INTO users (user_id, full_name, email, password_hash, created_at) VALUES
('U1', 'Nguyễn Minh An', 'an.nguyen@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U2', 'Trần Khánh Duy', 'duy.tran@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U3', 'Lê Thu Hằng', 'hang.le@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U4', 'Đỗ Kim Ngân', 'ngan.do@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U5', 'Phạm Quốc Huy', 'huy.pham@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U6', 'Hồ Minh Tuấn', 'tuan.ho@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U7', 'Nguyễn Chí Bảo', 'bao.nguyen@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U8', 'Lê Thanh Đức', 'duc.le@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U9', 'Hoàng Gia Khang', 'khang.hoang@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U10', 'Đỗ Vũ Mai Lan', 'lan.do@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U11', 'Phạm Hải Vy', 'vy.pham@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U12', 'Lê Mỹ Duyên', 'duyen.le@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U13', 'Huỳnh Ngọc Hà', 'ha.huynh@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U14', 'Trần Anh Quân', 'quan.tran@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U15', 'Nguyễn Hữu Long', 'long.nguyen@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U16', 'Dương Thanh Nhã', 'nha.duong@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U17', 'Trịnh Phương Thảo', 'thao.trinh@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U18', 'Bùi Hoàng Quý', 'quy.bui@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U19', 'Phạm Trung Kiên', 'kien.pham@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U20', 'Đinh Công Hoàng', 'hoang.dinh@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP),
('U_ADMIN', 'Super Admin Test', 'admin.test@example.com', '81dc9bdb52d04dc20036dbd8313ed055', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE full_name=VALUES(full_name), password_hash=VALUES(password_hash);

-- ======================
-- 3. TEAMS (Nhóm)
-- ======================
INSERT INTO teams (team_id, name, created_at) VALUES
('T_FE', 'Frontend Team', CURRENT_TIMESTAMP),
('T_BE', 'Backend Team', CURRENT_TIMESTAMP),
('T_UI', 'UI/UX Team', CURRENT_TIMESTAMP),
('T_BA', 'Business Analyst Team', CURRENT_TIMESTAMP),
('T_QA', 'Quality Assurance Team', CURRENT_TIMESTAMP),
('T_DEVOPS', 'DevOps Team', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- ======================
-- 4. TEAM MEMBERS
-- ======================
INSERT INTO team_members (team_id, user_id, role_id) VALUES
('T_FE', 'U1', 'R3'), ('T_FE', 'U2', 'R3'), ('T_FE', 'U3', 'R3'), ('T_FE', 'U4', 'R3'),
('T_BE', 'U5', 'R3'), ('T_BE', 'U6', 'R3'), ('T_BE', 'U7', 'R3'), ('T_BE', 'U8', 'R3'),
('T_UI', 'U9', 'R3'), ('T_UI', 'U10', 'R3'), ('T_UI', 'U11', 'R3'),
('T_BA', 'U12', 'R3'), ('T_BA', 'U13', 'R3'), ('T_BA', 'U14', 'R3'),
('T_QA', 'U15', 'R3'), ('T_QA', 'U16', 'R3'), ('T_QA', 'U17', 'R3'),
('T_DEVOPS', 'U18', 'R3'), ('T_DEVOPS', 'U19', 'R3'), ('T_DEVOPS', 'U20', 'R3'),
('T_BE', 'U_ADMIN', 'R1')
ON DUPLICATE KEY UPDATE role_id=VALUES(role_id);

-- ======================
-- 5. PROJECTS
-- ======================
INSERT INTO projects (project_id, team_id, name, description, created_at) VALUES
('P1', 'T_BA', 'Website Thương Mại Điện Tử (E-Commerce Web)', 'Xây dựng website bán hàng đa ngành tích hợp thanh toán và vận chuyển.', CURRENT_TIMESTAMP),
('P2', 'T_BA', 'Mobile App Đặt Lịch Dịch Vụ (Booking App)', 'Ứng dụng di động cho phép người dùng đặt lịch hẹn dịch vụ (salon, gym, khám bệnh).', CURRENT_TIMESTAMP),
('P3', 'T_BE', 'Hệ thống Authentication + Authorization (Auth Service)', 'Xây dựng Microservice quản lý đăng nhập, đăng ký, JWT và OAuth.', CURRENT_TIMESTAMP),
('P4', 'T_BA', 'Dashboard Quản Lý Nội Bộ (Admin Dashboard)', 'Giao diện quản trị, báo cáo và điều hành hệ thống.', CURRENT_TIMESTAMP),
('P5', 'T_BA', 'Mini AI Chatbot hỗ trợ khách hàng', 'Tích hợp mô hình ngôn ngữ lớn để trả lời tự động các câu hỏi của khách hàng.', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE name=VALUES(name), description=VALUES(description);

-- ======================
-- 6. PROJECT MEMBERS
-- ======================
INSERT INTO project_members (project_id, user_id, role_id) VALUES
('P1', 'U12', 'R2'), ('P1', 'U13', 'R3'), ('P1', 'U1', 'R3'), ('P1', 'U2', 'R3'), ('P1', 'U5', 'R3'), ('P1', 'U6', 'R3'), ('P1', 'U9', 'R3'), ('P1', 'U15', 'R3'), ('P1', 'U16', 'R3'), ('P1', 'U18', 'R3'),
('P2', 'U14', 'R2'), ('P2', 'U12', 'R3'), ('P2', 'U3', 'R3'), ('P2', 'U4', 'R3'), ('P2', 'U7', 'R3'), ('P2', 'U8', 'R3'), ('P2', 'U10', 'R3'), ('P2', 'U17', 'R3'), ('P2', 'U19', 'R3'),
('P3', 'U5', 'R2'), ('P3', 'U6', 'R3'), ('P3', 'U7', 'R3'), ('P3', 'U1', 'R3'), ('P3', 'U16', 'R3'), ('P3', 'U18', 'R3'), ('P3', 'U20', 'R3'),
('P4', 'U1', 'R2'), ('P4', 'U2', 'R3'), ('P4', 'U3', 'R3'), ('P4', 'U9', 'R3'), ('P4', 'U11', 'R3'), ('P4', 'U13', 'R3'), ('P4', 'U15', 'R3'),
('P5', 'U14', 'R2'), ('P5', 'U8', 'R3'), ('P5', 'U7', 'R3'), ('P5', 'U17', 'R3'), ('P5', 'U19', 'R3'), ('P5', 'U20', 'R3'),
('P4', 'U_ADMIN', 'R1')
ON DUPLICATE KEY UPDATE role_id=VALUES(role_id);

-- ======================
-- 7. TASKS
-- ======================
INSERT INTO tasks (task_id, project_id, title, description, status, priority, due_date, created_by, created_at) VALUES
('TK1', 'P1', 'Implement Home Page UI', 'Xây dựng giao diện trang chủ theo thiết kế UI/UX.', 'Todo', 'Normal', '2025-12-01', 'U13', CURRENT_TIMESTAMP),
('TK2', 'P1', 'Product Detail UI + Responsive', 'Phát triển trang chi tiết sản phẩm, đảm bảo hiển thị tốt trên di động.', 'Todo', 'High', '2025-12-10', 'U13', CURRENT_TIMESTAMP),
('TK3', 'P1', 'API Products (CRUD)', 'Xây dựng API cho phép Thêm, Đọc, Cập nhật, Xóa sản phẩm.', 'Todo', 'High', '2025-11-25', 'U12', CURRENT_TIMESTAMP),
('TK4', 'P1', 'Payment Integration', 'Tích hợp cổng thanh toán bên thứ ba (ví dụ: VNPAY/Momo).', 'Todo', 'High', '2025-12-15', 'U12', CURRENT_TIMESTAMP),
('TK5', 'P1', 'Wireframe Shop Flow', 'Thiết kế Wireframe và User Flow cho toàn bộ quá trình mua hàng.', 'In Progress', 'Normal', '2025-11-20', 'U12', CURRENT_TIMESTAMP),
('TK6', 'P1', 'Test payment flow', 'Xây dựng kịch bản và thực hiện kiểm thử end-to-end luồng thanh toán.', 'Todo', 'High', '2025-12-16', 'U12', CURRENT_TIMESTAMP),
('TK7', 'P1', 'Viết SRS + Use Case', 'Tài liệu đặc tả yêu cầu phần mềm và các trường hợp sử dụng.', 'Done', 'Normal', '2025-11-15', 'U12', CURRENT_TIMESTAMP),
('TK8', 'P2', 'Write booking UI on React Native', 'Xây dựng giao diện đặt lịch trên ứng dụng di động.', 'Todo', 'Normal', '2025-12-05', 'U14', CURRENT_TIMESTAMP),
('TK9', 'P2', 'API schedule / booking', 'Xây dựng các API quản lý lịch hẹn và đặt chỗ.', 'Todo', 'High', '2025-12-10', 'U14', CURRENT_TIMESTAMP),
('TK10', 'P2', 'Prototype mobile screens', 'Tạo bản mẫu (prototype) chi tiết cho các màn hình di động.', 'In Progress', 'Normal', '2025-11-25', 'U14', CURRENT_TIMESTAMP),
('TK11', 'P2', 'Test mobile app trên 3 thiết bị', 'Kiểm thử khả năng tương thích của ứng dụng trên iOS, Android và Tablet.', 'Todo', 'High', '2025-12-20', 'U12', CURRENT_TIMESTAMP),
('TK12', 'P2', 'Requirement gathering', 'Thu thập và phân tích yêu cầu nghiệp vụ chi tiết.', 'Done', 'Normal', '2025-11-12', 'U14', CURRENT_TIMESTAMP),
('TK13', 'P3', 'JWT Access/Refresh token', 'Phát triển logic tạo, kiểm tra và làm mới JWT.', 'Todo', 'High', '2025-11-28', 'U5', CURRENT_TIMESTAMP),
('TK14', 'P3', 'OAuth2 Google Login', 'Tích hợp đăng nhập thông qua Google OAuth2.', 'Todo', 'Normal', '2025-12-05', 'U5', CURRENT_TIMESTAMP),
('TK15', 'P3', 'CI/CD pipeline', 'Xây dựng pipeline tự động hóa triển khai (Deployment) cho Auth Service.', 'In Progress', 'High', '2025-12-10', 'U5', CURRENT_TIMESTAMP),
('TK16', 'P3', 'Test login & token expiration', 'Kiểm thử bảo mật đăng nhập và cơ chế hết hạn token.', 'Todo', 'Normal', '2025-12-12', 'U7', CURRENT_TIMESTAMP),
('TK17', 'P4', 'Admin table UI + pagination', 'Xây dựng giao diện bảng quản trị với chức năng phân trang.', 'Todo', 'Normal', '2025-11-30', 'U13', CURRENT_TIMESTAMP),
('TK18', 'P4', 'Dashboard charts', 'Thiết kế và triển khai các biểu đồ hiển thị dữ liệu trên Dashboard.', 'In Progress', 'Normal', '2025-12-05', 'U13', CURRENT_TIMESTAMP),
('TK19', 'P4', 'Functional specification', 'Viết tài liệu đặc tả chức năng chi tiết cho toàn bộ Dashboard.', 'Done', 'Normal', '2025-11-18', 'U13', CURRENT_TIMESTAMP),
('TK20', 'P4', 'Regression test', 'Thực hiện kiểm thử hồi quy cho toàn bộ chức năng hiện có.', 'Todo', 'Low', '2025-12-10', 'U1', CURRENT_TIMESTAMP),
('TK21', 'P5', 'LLM API integration', 'Tích hợp API của mô hình ngôn ngữ lớn (LLM) vào Backend.', 'Todo', 'High', '2025-12-15', 'U14', CURRENT_TIMESTAMP),
('TK22', 'P5', 'Deploy inference server', 'Triển khai máy chủ suy luận (Inference Server) cho mô hình AI.', 'Todo', 'High', '2025-12-20', 'U14', CURRENT_TIMESTAMP),
('TK23', 'P5', 'Test conversation flows', 'Kiểm thử các kịch bản hội thoại phức tạp của Chatbot.', 'Todo', 'Normal', '2025-12-22', 'U14', CURRENT_TIMESTAMP),
('TK24', 'P5', 'Business flow diagrams', 'Thiết kế sơ đồ luồng nghiệp vụ của Chatbot.', 'Done', 'Normal', '2025-11-15', 'U14', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE title=VALUES(title), description=VALUES(description), status=VALUES(status), priority=VALUES(priority);

-- ======================
-- 8. TASK ASSIGNEES
-- ======================
INSERT INTO task_assignees (task_id, user_id) VALUES
('TK1', 'U1'), ('TK2', 'U2'), ('TK3', 'U5'), ('TK4', 'U6'), ('TK5', 'U9'), ('TK6', 'U15'), ('TK6', 'U16'), ('TK7', 'U12'),
('TK8', 'U3'), ('TK9', 'U7'), ('TK10', 'U10'), ('TK11', 'U17'), ('TK12', 'U14'),
('TK13', 'U6'), ('TK14', 'U7'), ('TK15', 'U18'), ('TK15', 'U20'), ('TK16', 'U16'),
('TK17', 'U1'), ('TK18', 'U9'), ('TK19', 'U13'), ('TK20', 'U15'),
('TK21', 'U8'), ('TK22', 'U19'), ('TK23', 'U17'), ('TK24', 'U14')
ON DUPLICATE KEY UPDATE task_id=VALUES(task_id);

-- ======================
-- 9. LABELS
-- ======================
INSERT INTO labels (label_id, team_id, name) VALUES
('L1', 'T_FE', 'frontend'),
('L2', 'T_BE', 'backend'),
('L3', 'T_UI', 'ui-ux'),
('L4', 'T_BA', 'analysis'),
('L5', 'T_QA', 'testing'),
('L6', 'T_DEVOPS', 'devops'),
('L7', 'T_BE', 'api'),
('L8', 'T_BE', 'database'),
('L9', 'T_BE', 'security'),
('L10', 'T_BE', 'performance'),
('L11', 'T_QA', 'bug'),
('L12', 'T_BE', 'ai')
ON DUPLICATE KEY UPDATE name=VALUES(name);

-- ======================
-- 10. TASK LABELS
-- ======================
INSERT INTO task_labels (task_id, label_id) VALUES
('TK1', 'L1'), ('TK1', 'L3'), ('TK2', 'L1'), ('TK2', 'L3'), ('TK3', 'L2'), ('TK3', 'L7'),
('TK4', 'L2'), ('TK4', 'L9'), ('TK4', 'L7'), ('TK5', 'L3'), ('TK6', 'L5'), ('TK6', 'L7'), ('TK7', 'L4'),
('TK8', 'L1'), ('TK9', 'L2'), ('TK9', 'L7'), ('TK10', 'L3'), ('TK11', 'L5'), ('TK12', 'L4'),
('TK13', 'L2'), ('TK13', 'L9'), ('TK14', 'L2'), ('TK14', 'L9'), ('TK15', 'L6'), ('TK16', 'L5'), ('TK16', 'L9'),
('TK17', 'L1'), ('TK18', 'L3'), ('TK19', 'L4'), ('TK20', 'L5'), ('TK20', 'L10'),
('TK21', 'L2'), ('TK21', 'L12'), ('TK22', 'L6'), ('TK22', 'L12'), ('TK23', 'L5'), ('TK23', 'L12'), ('TK24', 'L4')
ON DUPLICATE KEY UPDATE task_id=VALUES(task_id);

-- ======================
-- 11. CHECKLISTS
-- ======================
INSERT INTO checklists (checklist_id, task_id, title) VALUES
('CL1', 'TK1', 'Kiểm tra Trang Chủ'),
('CL2', 'TK13', 'Checklist API Login')
ON DUPLICATE KEY UPDATE title=VALUES(title);

-- ======================
-- 12. CHECKLIST ITEMS
-- ======================
INSERT INTO checklist_items (item_id, checklist_id, content, is_done) VALUES
('CLI1', 'CL1', 'Header', TRUE),
('CLI2', 'CL1', 'Banner', FALSE),
('CLI3', 'CL1', 'Product grid', FALSE),
('CLI4', 'CL1', 'Footer', TRUE),
('CLI5', 'CL2', 'Validate email', TRUE),
('CLI6', 'CL2', 'Hash password', TRUE),
('CLI7', 'CL2', 'Generate JWT', FALSE),
('CLI8', 'CL2', 'Unit test', FALSE)
ON DUPLICATE KEY UPDATE content=VALUES(content), is_done=VALUES(is_done);

-- ======================
-- 13. COMMENTS
-- ======================
INSERT INTO comments (comment_id, task_id, user_id, body, created_at) VALUES
('CM1', 'TK1', 'U12', 'Task này cần ưu tiên, thiết kế đã được duyệt final.', CURRENT_TIMESTAMP),
('CM2', 'TK5', 'U9', 'Đã hoàn thành Wireframe cho phần Giỏ hàng. Cần feedback từ BA.', CURRENT_TIMESTAMP),
('CM3', 'TK15', 'U18', 'Sử dụng GitLab CI/CD hay Jenkins?', CURRENT_TIMESTAMP)
ON DUPLICATE KEY UPDATE body=VALUES(body);

