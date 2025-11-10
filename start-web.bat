@echo off
echo ========================================
echo   Task Management System - Starting...
echo ========================================
echo.
echo Checking database connection...
echo Database: task_manager_db
echo Port: 8082
echo.
echo Starting Spring Boot application...
echo.
echo Application will be available at: http://localhost:8082
echo.
echo Login credentials:
echo   Email: admin.test@example.com
echo   Password: 1234
echo.
echo Press Ctrl+C to stop the application
echo.
echo ========================================
echo.

gradlew.bat bootRun

pause

