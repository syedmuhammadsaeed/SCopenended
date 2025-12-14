@echo off
echo ================================
echo   Ticket Machine - Compiler
echo ================================
echo.
echo Compiling Java files...
javac Database.java LoginScreen.java TicketMachine.java AdminPanel.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ================================
    echo   Compilation Successful!
    echo ================================
    echo.
    echo Starting Ticket Machine Login...
    echo.
    echo Default Admin Password: admin123
    echo.
    java LoginScreen
) else (
    echo.
    echo ================================
    echo   Compilation Failed!
    echo ================================
    echo Please check the error messages above.
    pause
)

