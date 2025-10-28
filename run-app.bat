@echo off
echo ========================================
echo   Note-Taking Application Launcher
echo ========================================
echo.

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher
    echo Download from: https://www.oracle.com/java/technologies/downloads/
    pause
    exit /b 1
)

echo [1/3] Checking Java installation...
java -version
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

echo [2/3] Checking Maven installation...
mvn -version
echo.

echo [3/3] Starting the application...
echo.
echo NOTE: Make sure MySQL is running and database 'notesdb' is created!
echo.
echo Starting Spring Boot application...
echo.

REM Run the application
mvn spring-boot:run

pause

