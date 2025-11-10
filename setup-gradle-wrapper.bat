@echo off
echo Setting up Gradle Wrapper...

if not exist "gradle\wrapper" mkdir gradle\wrapper

echo Downloading Gradle Wrapper JAR...
powershell -Command "Invoke-WebRequest -Uri 'https://raw.githubusercontent.com/gradle/gradle/master/gradle/wrapper/gradle-wrapper.jar' -OutFile 'gradle\wrapper\gradle-wrapper.jar'"

if exist "gradle\wrapper\gradle-wrapper.jar" (
    echo Gradle Wrapper setup completed successfully!
    echo You can now use: gradlew.bat bootRun
) else (
    echo Failed to download Gradle Wrapper JAR.
    echo Please download manually from: https://github.com/gradle/gradle/blob/master/gradle/wrapper/gradle-wrapper.jar
    echo Or install Gradle and run: gradle wrapper
)

pause

