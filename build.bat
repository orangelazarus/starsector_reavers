@echo off
REM Build script for Reavers mod

echo Building Reavers mod...

REM Set your Starsector installation directory here
set STARSECTOR_DIR=..\..\..\starsector

REM Check if Starsector directory exists
if not exist "%STARSECTOR_DIR%" (
    echo ERROR: Starsector directory not found at %STARSECTOR_DIR%
    echo Please edit build.bat and set STARSECTOR_DIR to your Starsector installation path
    pause
    exit /b 1
)

REM Create jars directory if it doesn't exist
if not exist "jars" mkdir jars
if not exist "temp_classes" mkdir temp_classes

REM Compile Java sources
echo Compiling Java sources...
javac -cp "%STARSECTOR_DIR%\starsector-core\starfarer.api.jar;%STARSECTOR_DIR%\starsector-core\lwjgl.jar" ^
    -d temp_classes ^
    -sourcepath src ^
    src\data\scripts\*.java ^
    src\data\scripts\world\*.java ^
    src\data\scripts\world\systems\*.java

if errorlevel 1 (
    echo ERROR: Compilation failed
    pause
    exit /b 1
)

REM Create JAR
echo Creating JAR file...
cd temp_classes
jar -cf ..\jars\reavers.jar data\
cd ..

REM Clean up
rmdir /s /q temp_classes

echo Build complete! JAR file created at jars\reavers.jar
echo.
echo To install:
echo 1. Copy this entire mod folder to your Starsector\mods\ directory
echo 2. Enable the mod in the Starsector launcher
echo 3. Start a new game to see the Reaver faction
echo.
pause
