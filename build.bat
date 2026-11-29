@echo off
setlocal EnableDelayedExpansion

cd /d "%~dp0"

set "JAVAC_CMD=javac"
set "JAR_CMD=jar"
if defined JAVA_HOME (
    if exist "%JAVA_HOME%\bin\javac.exe" set "JAVAC_CMD=%JAVA_HOME%\bin\javac.exe"
    if exist "%JAVA_HOME%\bin\jar.exe" set "JAR_CMD=%JAVA_HOME%\bin\jar.exe"
)

set "BUILD_DIR=build\classes"
set "SOURCES_FILE=build\sources.txt"
set "JAR_NAME=OS_Project.jar"
set "MAIN_CLASS=src.Gui.MainApp"

if exist "build" rmdir /s /q "build"
mkdir "%BUILD_DIR%"

type nul > "%SOURCES_FILE%"
for /r "src" %%F in (*.java) do (
    set "FILE_PATH=%%~fF"
    set "FILE_PATH=!FILE_PATH:\=/!"
    echo "!FILE_PATH!">>"%SOURCES_FILE%"
)

echo Compiling Java sources...
"%JAVAC_CMD%" -encoding UTF-8 -d "%BUILD_DIR%" @"%SOURCES_FILE%"
if errorlevel 1 (
    echo [ERROR] Compilation failed.
    exit /b 1
)

echo Packaging %JAR_NAME%...
"%JAR_CMD%" cfe "%JAR_NAME%" %MAIN_CLASS% -C "%BUILD_DIR%" .
if errorlevel 1 (
    echo [ERROR] Failed to create %JAR_NAME%.
    exit /b 1
)

rmdir /s /q "build"

echo Build succeeded: %JAR_NAME%
echo Run with: java -jar %JAR_NAME%
endlocal
