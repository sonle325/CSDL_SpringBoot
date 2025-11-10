# Hệ thống Quản lý Công việc IT - Task Management System

Hệ thống quản lý công việc đội nhóm IT được xây dựng bằng Java Spring Boot và MySQL.

## Tính năng

- ✅ Quản lý Users & Teams
- ✅ Quản lý Projects
- ✅ Quản lý Tasks với Status (Todo, In Progress, Done) và Priority (Low, Normal, High)
- ✅ Quản lý Comments trên Tasks
- ✅ Quản lý Checklists và Checklist Items
- ✅ Quản lý Labels và Task Labels
- ✅ Phân quyền theo Roles (Admin, Manager, Member)
- ✅ Authentication & Authorization với Spring Security
- ✅ Giao diện web đẹp với Bootstrap 5 và Thymeleaf

## Yêu cầu hệ thống

- Java 17 hoặc cao hơn
- Gradle 8.5+ (hoặc sử dụng Gradle Wrapper có sẵn)
- MySQL 8.0+
- MySQL Workbench (để import database)

## Cài đặt và chạy ứng dụng

### 1. Tạo database

Mở MySQL Workbench và tạo database mới:

```sql
CREATE DATABASE task_manager_db;
USE task_manager_db;
```

### 2. Import dữ liệu

Chạy file SQL trong MySQL Workbench:
- File: `src/main/resources/data.sql`

Hoặc chạy trực tiếp trong MySQL Workbench bằng cách copy toàn bộ nội dung file `data.sql` và execute.

### 3. Cấu hình database

Cập nhật thông tin kết nối database trong file `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/task_manager_db?createDatabaseIfNotExist=true&useSSL=false&serverTimezone=UTC&characterEncoding=UTF-8
spring.datasource.username=root
spring.datasource.password=your_password
```

Thay `your_password` bằng mật khẩu MySQL của bạn.

### 4. Chạy ứng dụng

**Với Gradle:**

```bash
# Build project
gradlew.bat build

# Chạy ứng dụng
gradlew.bat bootRun
```

**Hoặc với Gradle Wrapper (nếu đã cài Gradle):**

```bash
# Build project
./gradlew build

# Chạy ứng dụng
./gradlew bootRun
```

**Hoặc chạy trực tiếp từ IDE (IntelliJ IDEA, Eclipse, VS Code):**
- Mở project như Gradle project
- Chạy class `TaskManagementApplication.java`

### 5. Truy cập ứng dụng

Mở trình duyệt và truy cập: `http://localhost:8082`

**Lưu ý**: Port mặc định là 8082 (có thể thay đổi trong `application.properties`)

## Đăng nhập

### Tài khoản mặc định:

- **Email**: `admin.test@example.com`
- **Password**: `1234`

Hoặc sử dụng bất kỳ tài khoản nào khác trong database với mật khẩu `1234`:

- `an.nguyen@example.com` / `1234`
- `duy.tran@example.com` / `1234`
- `hang.le@example.com` / `1234`
- ... (xem file data.sql để xem danh sách đầy đủ)

## Cấu trúc Project

```
src/
├── main/
│   ├── java/
│   │   └── com/qlcvdn/taskmanagement/
│   │       ├── config/          # Security Configuration
│   │       ├── controller/      # Web Controllers
│   │       ├── dto/             # Data Transfer Objects
│   │       ├── entity/          # JPA Entities
│   │       ├── repository/      # JPA Repositories
│   │       └── service/         # Business Logic Services
│   └── resources/
│       ├── templates/           # Thymeleaf Templates
│       ├── application.properties
│       └── data.sql            # Database Data
```

## Database Schema

Hệ thống sử dụng các bảng chính:

- `users` - Người dùng
- `teams` - Nhóm/Team
- `team_members` - Thành viên team
- `projects` - Dự án
- `project_members` - Thành viên dự án
- `tasks` - Công việc
- `task_assignees` - Người được giao việc
- `comments` - Bình luận
- `checklists` - Danh sách kiểm tra
- `checklist_items` - Mục trong danh sách kiểm tra
- `labels` - Nhãn
- `task_labels` - Nhãn của task
- `roles` - Vai trò

## Tính năng chi tiết

### Dashboard
- Hiển thị thống kê tổng quan: số teams, projects, tasks, done tasks
- Hiển thị danh sách tasks gần đây (10 tasks mới nhất)

### Teams
- Xem danh sách teams
- Xem chi tiết team
- Hiển thị team members với roles
- Hiển thị các projects trong team

### Projects
- Xem danh sách projects
- Xem chi tiết project
- Hiển thị project members với roles
- Hiển thị các tasks trong project
- Tạo task mới từ project

### Tasks
- Xem danh sách tasks
- Tạo task mới
- Chỉnh sửa task (preserve createdBy và createdAt)
- Xóa task
- Xem chi tiết task với đầy đủ thông tin
- **Quản lý Assignees**: Assign/Remove users cho task
- **Quản lý Labels**: Thêm/Remove labels cho task
- Thêm comments vào task
- Hiển thị checklists và checklist items
- Hiển thị status (Todo, In Progress, Done) với màu sắc
- Hiển thị priority (Low, Normal, High) với màu sắc

## Công nghệ sử dụng

- **Backend**: Spring Boot 3.2.0
- **Database**: MySQL 8.0
- **ORM**: Spring Data JPA / Hibernate
- **Security**: Spring Security
- **Frontend**: Thymeleaf, Bootstrap 5
- **Build Tool**: Gradle 8.5

## Tính năng nổi bật

- ✅ **Quản lý Assignees**: Assign và remove users cho tasks
- ✅ **Quản lý Labels**: Thêm và remove labels cho tasks
- ✅ **Comments**: Thêm comments vào tasks với timestamp
- ✅ **Checklists**: Hiển thị checklists và checklist items
- ✅ **Team/Project Members**: Hiển thị members với roles
- ✅ **Status & Priority**: Visual badges với màu sắc
- ✅ **Error Handling**: Xử lý lỗi khi không tìm thấy resource
- ✅ **Duplicate Prevention**: Ngăn chặn assign user/label trùng lặp
- ✅ **Responsive Design**: Giao diện đẹp, responsive trên mọi thiết bị

## Lưu ý

- Mật khẩu được lưu dưới dạng MD5 hash (sử dụng custom MD5PasswordEncoder)
- Database sẽ tự động tạo tables khi chạy ứng dụng lần đầu (spring.jpa.hibernate.ddl-auto=update)
- File data.sql chứa dữ liệu mẫu để test ứng dụng (20 users, 6 teams, 5 projects, 24 tasks)
- Tất cả các tính năng đã được test và hoạt động tốt
- Hệ thống sẵn sàng để sử dụng và demo

## Hỗ trợ

Nếu gặp vấn đề, vui lòng kiểm tra:
1. MySQL đã được cài đặt và chạy
2. Database đã được tạo và import dữ liệu
3. Thông tin kết nối database trong application.properties đúng
4. Port 8082 chưa bị sử dụng bởi ứng dụng khác (hoặc thay đổi port trong application.properties)

