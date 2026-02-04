@echo off
echo ========================================
echo  Hospital Management System
echo ========================================
echo.
echo Starting the system...
echo.

cd src
java utils.Mian2

if %ERRORLEVEL% NEQ 0 (
    echo.
    echo [ERROR] Program terminated with an error
    echo.
    echo Possible issues:
    echo - SQL Server is not running
    echo - Database 'Hospital' doesn't exist
    echo - JDBC driver not found
    echo - Code needs to be compiled (run SETUP.bat)
    echo.
    echo Solutions:
    echo 1. Run SETUP.bat first
    echo 2. Make sure SQL Server is running
    echo 3. Check docs/DATABASE_SETUP.md
    echo.
)

cd ..
pause

