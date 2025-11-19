# Database Operations - Thao tác Database

## ✅ Xác nhận: Tất cả thao tác trên giao diện đều lưu vào Database MySQL

### Cách hoạt động

1. **JPA Repository Pattern**
   - Tất cả Services sử dụng JPA Repository
   - `repository.save()` → Lưu vào database
   - `repository.deleteById()` → Xóa khỏi database
   - `repository.findAll()` → Đọc từ database

2. **Cấu hình JPA**
   ```properties
   spring.jpa.hibernate.ddl-auto=update
   spring.datasource.url=jdbc:mysql://localhost:3306/task_manager_db
   ```
   - `ddl-auto=update`: Tự động cập nhật schema
   - Kết nối trực tiếp đến MySQL database
   - Mọi thay đổi được commit vào database ngay lập tức

3. **Transaction Management**
   - Spring Boot tự động quản lý transactions
   - Mỗi thao tác save/delete là một transaction
   - Đảm bảo data consistency

### Các thao tác CRUD đã được implement

#### ✅ Tasks
- **Create**: `/tasks/create` → `taskRepository.save()` → Lưu vào `tasks` table
- **Read**: `/tasks` → `taskRepository.findAll()` → Đọc từ `tasks` table
- **Update**: `/tasks/{id}/edit` → `taskRepository.save()` → Cập nhật `tasks` table
- **Delete**: `/tasks/{id}/delete` → `taskRepository.deleteById()` → Xóa khỏi `tasks` table

#### ✅ Teams
- **Create**: `/teams/create` → `teamRepository.save()` → Lưu vào `teams` table
- **Read**: `/teams` → `teamRepository.findAll()` → Đọc từ `teams` table
- **Update**: `/teams/{id}/edit` → `teamRepository.save()` → Cập nhật `teams` table
- **Delete**: `/teams/{id}/delete` → `teamRepository.deleteById()` → Xóa khỏi `teams` table

#### ✅ Projects
- **Create**: `/projects/create` → `projectRepository.save()` → Lưu vào `projects` table
- **Read**: `/projects` → `projectRepository.findAll()` → Đọc từ `projects` table
- **Update**: `/projects/{id}/edit` → `projectRepository.save()` → Cập nhật `projects` table
- **Delete**: `/projects/{id}/delete` → `projectRepository.deleteById()` → Xóa khỏi `projects` table

#### ✅ Comments
- **Create**: `/tasks/{id}/comments` → `commentRepository.save()` → Lưu vào `comments` table
- **Read**: Hiển thị trong task detail → `commentRepository.findByTaskTaskId()` → Đọc từ `comments` table

#### ✅ Task Assignees
- **Create**: `/tasks/{id}/assignees` → `taskAssigneeRepository.save()` → Lưu vào `task_assignees` table
- **Delete**: `/tasks/{id}/assignees/{userId}/remove` → `taskAssigneeRepository.deleteById()` → Xóa khỏi `task_assignees` table

#### ✅ Task Labels
- **Create**: `/tasks/{id}/labels` → `taskLabelRepository.save()` → Lưu vào `task_labels` table
- **Delete**: `/tasks/{id}/labels/{labelId}/remove` → `taskLabelRepository.deleteById()` → Xóa khỏi `task_labels` table

### Kiểm tra Database Operations

#### Cách 1: Xem SQL Logs
Với `spring.jpa.show-sql=true`, bạn có thể thấy tất cả SQL queries trong console:
```sql
Hibernate: insert into tasks (created_at, created_by, description, due_date, priority, project_id, status, task_id, title) values (?, ?, ?, ?, ?, ?, ?, ?, ?)
Hibernate: update tasks set created_at=?, created_by=?, description=?, due_date=?, priority=?, project_id=?, status=?, title=? where task_id=?
Hibernate: delete from tasks where task_id=?
```

#### Cách 2: Kiểm tra trực tiếp trong MySQL
```sql
-- Xem tasks
SELECT * FROM tasks;

-- Xem teams
SELECT * FROM teams;

-- Xem projects
SELECT * FROM projects;

-- Xem comments
SELECT * FROM comments;

-- Xem task_assignees
SELECT * FROM task_assignees;
```

#### Cách 3: Restart ứng dụng
- Nếu dữ liệu được lưu vào database, sau khi restart ứng dụng, dữ liệu vẫn còn
- Nếu chỉ lưu trong memory, sau khi restart sẽ mất

### Ví dụ thực tế

1. **Tạo Task mới**:
   - Vào `/tasks/create`
   - Điền thông tin và Submit
   - → SQL: `INSERT INTO tasks ...`
   - → Kiểm tra MySQL: `SELECT * FROM tasks WHERE task_id = 'TK...'`

2. **Sửa Task**:
   - Vào `/tasks/{id}/edit`
   - Thay đổi thông tin và Submit
   - → SQL: `UPDATE tasks SET ... WHERE task_id = ?`
   - → Kiểm tra MySQL: Dữ liệu đã được cập nhật

3. **Xóa Task**:
   - Click Delete trên task
   - → SQL: `DELETE FROM tasks WHERE task_id = ?`
   - → Kiểm tra MySQL: Task đã bị xóa

4. **Thêm Comment**:
   - Thêm comment trên task detail
   - → SQL: `INSERT INTO comments ...`
   - → Kiểm tra MySQL: `SELECT * FROM comments WHERE task_id = ?`

### Lưu ý quan trọng

1. **Database Connection**: Đảm bảo MySQL đang chạy và database `task_manager_db` đã được tạo
2. **Transaction**: Mỗi thao tác là một transaction, nếu có lỗi sẽ rollback
3. **Cascade Delete**: Khi xóa project, các tasks liên quan cũng bị xóa (nếu có cascade)
4. **Foreign Keys**: Đảm bảo foreign keys được thiết lập đúng để đảm bảo data integrity

### Kết luận

✅ **Tất cả thao tác CRUD trên giao diện web đều được lưu vào database MySQL**
✅ **Dữ liệu persist ngay lập tức sau mỗi thao tác**
✅ **Sau khi restart ứng dụng, dữ liệu vẫn còn trong database**
✅ **Có thể kiểm tra bằng cách xem SQL logs hoặc query trực tiếp trong MySQL**

