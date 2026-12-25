@echo off
set "JAVA_HOME=C:\Java\jdk-17"
set "PATH=%JAVA_HOME%\bin;%PATH%"

echo Compilation et tests avec Kotlin...
kotlinc -version
if %ERRORLEVEL% NEQ 0 (
    echo Installation de kotlin ou compilation directe...
)
javac -version
echo Java OK.
