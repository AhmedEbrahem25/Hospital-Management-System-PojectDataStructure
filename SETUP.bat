@echo off
echo ========================================
echo  Hospital Management System - Setup
echo ========================================
echo.

echo Step 1: Checking Java...
java -version
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Java is not installed!
    echo Please install Java JDK 21 or later
    pause
    exit /b 1
)
echo [OK] Java is installed
echo.

echo Step 2: Creating Database...
echo Please make sure SQL Server is running on 127.0.0.1:1434
echo.
echo Running database setup script...
sqlcmd -S 127.0.0.1,1434 -i "database\Hospital_Database_Schema.sql"
if %ERRORLEVEL% NEQ 0 (
    echo [WARNING] Database setup may have failed
    echo Please run database\Hospital_Database_Schema.sql manually in SSMS
    echo.
) else (
    echo [OK] Database created successfully
    echo.
)

echo Step 3: Compiling Java files...
cd src
javac datastructures\*.java models\*.java utils\*.java
if %ERRORLEVEL% NEQ 0 (
    echo [ERROR] Compilation failed!
    echo Please check your Java files for errors
    cd ..
    pause
    exit /b 1
)
echo [OK] Compilation successful
cd ..
echo.

echo ========================================
echo  Setup Complete!
echo ========================================
echo.
echo To run the Hospital Management System:
echo   Run: RUN.bat
echo.
echo Or manually:
echo   cd src
echo   java utils.Mian2
echo.
pause

