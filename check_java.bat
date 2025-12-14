@echo off
echo ========================================
echo   Java Installation Check
echo ========================================
echo.

echo Checking for Java Runtime (java)...
java -version 2>&1
echo.

echo Checking for Java Compiler (javac)...
javac -version 2>&1
echo.

if %ERRORLEVEL% EQU 0 (
    echo ========================================
    echo   Java is installed! Ready to compile.
    echo ========================================
) else (
    echo ========================================
    echo   Java NOT found!
    echo ========================================
    echo.
    echo Please install Java JDK from:
    echo https://www.oracle.com/java/technologies/downloads/
    echo.
    echo OR
    echo.
    echo https://adoptium.net/
    echo.
)

echo.
pause
