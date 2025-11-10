# Hướng dẫn chạy ứng dụng

## Đã chuyển sang Gradle

Project đã được chuyển từ Maven sang Gradle thành công!

## Cách chạy ứng dụng

### 1. Đảm bảo database đã được setup

- Tạo database `task_manager_db` trong MySQL
- Import dữ liệu từ file `src/main/resources/data.sql`

### 2. Cấu hình database

Kiểm tra file `src/main/resources/application.properties`:
- Database: `task_manager_db`
- Username: `root`
- Password: `Sonkdhy2005@` (hoặc password MySQL của bạn)
- Port: `8082`

### 3. Chạy ứng dụng

**Cách 1: Sử dụng Gradle Wrapper (Khuyến nghị)**

```bash
# Windows
gradlew.bat bootRun

# Linux/Mac
./gradlew bootRun
```

**Cách 2: Build và chạy JAR**

```bash
# Build
gradlew.bat build

# Chạy JAR
java -jar build/libs/task-management-1.0.0.jar
```

**Cách 3: Chạy từ IDE**

- Mở project như Gradle project trong IntelliJ IDEA / Eclipse
- Chạy class `TaskManagementApplication.java`

### 4. Truy cập ứng dụng

Mở trình duyệt và truy cập:
- URL: `http://localhost:8082`
- Login: `admin.test@example.com`
- Password: `1234`

## Kiểm tra ứng dụng đang chạy

Ứng dụng đang chạy nếu bạn thấy:
- Log: "Started TaskManagementApplication"
- Có thể truy cập `http://localhost:8082` trong browser
- Không có lỗi trong console

## Troubleshooting

### Lỗi kết nối database
- Kiểm tra MySQL đã chạy chưa
- Kiểm tra username/password trong `application.properties`
- Kiểm tra database `task_manager_db` đã được tạo chưa

### Lỗi port đã được sử dụng
- Thay đổi port trong `application.properties`: `server.port=8083`
- Hoặc đóng ứng dụng đang sử dụng port 8082

### Lỗi build
- Xóa thư mục `build/` và `.gradle/`
- Chạy lại: `gradlew.bat clean build`

## Các lệnh Gradle hữu ích

```bash
# Build project
gradlew.bat build

# Chạy ứng dụng
gradlew.bat bootRun

# Clean build
gradlew.bat clean build

# Xem tasks
gradlew.bat tasks

# Chạy tests
gradlew.bat test
```

