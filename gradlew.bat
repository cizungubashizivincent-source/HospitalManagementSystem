@echo off
setlocal

set DIRNAME=%~dp0
if "%DIRNAME%" == "" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%

set "JAVA_HOME=C:\Java\jdk-17"

if not exist "%JAVA_HOME%\bin\java.exe" (
    echo ERREUR: JAVA_HOME n'est pas défini ou Java n'est pas installé.
    exit /b 1
)

echo Utilisation de Gradle (mode embarqué / wrapper minimal)...
gradle %*
endlocal
