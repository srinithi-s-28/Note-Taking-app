@echo off
echo ========================================
echo   Note-Taking Application Builder
echo ========================================
echo.

REM Check if Maven is installed
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Maven is not installed or not in PATH
    echo Please install Maven
    echo Download from: https://maven.apache.org/download.cgi
    pause
    exit /b 1
)

echo [1/2] Cleaning previous builds...
mvn clean
echo.

echo [2/2] Building the application...
mvn install
echo.

if %errorlevel% equ 0 (
    echo ========================================
    echo   Build Successful!
    echo ========================================
    echo.
    echo JAR file created at: target\note-taking-app-1.0.0.jar
    echo.
    echo To run the application:
    echo   1. Using Maven: mvn spring-boot:run
    echo   2. Using JAR: java -jar target\note-taking-app-1.0.0.jar
    echo   3. Double-click: run-app.bat
    echo.
) else (
    echo ========================================
    echo   Build Failed!
    echo ========================================
    echo Please check the error messages above
    echo.
)

pause

