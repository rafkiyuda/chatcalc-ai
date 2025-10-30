@echo off
echo ========================================
echo Calculator with AI - Build Script
echo ========================================
echo.

REM Build classpath from all JARs in lib folder
set CLASSPATH=bin
for %%i in (lib\*.jar) do call :addToClasspath %%i
goto :compile

:addToClasspath
set CLASSPATH=%CLASSPATH%;%1
goto :eof

:compile
echo Building classpath with libraries...
echo Classpath: %CLASSPATH%
echo.

echo Compiling Calculator application...
javac -cp "%CLASSPATH%" -d bin src/com/calculator/*.java src/com/calculator/model/*.java src/com/calculator/ui/*.java src/com/calculator/constants/*.java src/com/calculator/service/*.java

if %ERRORLEVEL% EQU 0 (
    echo.
    echo ========================================
    echo Compilation successful!
    echo ========================================
    echo.
    echo Running Calculator application...
    echo.
    java -cp "%CLASSPATH%" com.calculator.Main
) else (
    echo.
    echo ========================================
    echo Compilation failed!
    echo ========================================
    echo.
    echo Please make sure:
    echo 1. All JAR files are in the lib folder
    echo 2. Java JDK is installed and in PATH
    echo.
    echo Run: SETUP_NO_MAVEN.md for instructions
    echo.
    pause
)
