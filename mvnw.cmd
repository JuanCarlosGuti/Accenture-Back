@echo off
REM Maven Wrapper script for Windows

setlocal

set MAVEN_BASEDIR=%~dp0
set WRAPPER_JAR=%MAVEN_BASEDIR%.mvn\wrapper\maven-wrapper.jar

REM Download wrapper JAR if needed
if not exist "%WRAPPER_JAR%" (
    echo Downloading Maven wrapper...
    mkdir "%MAVEN_BASEDIR%.mvn\wrapper" 2>nul
    powershell -Command "Invoke-WebRequest -Uri 'https://repo.maven.apache.org/maven2/org/apache/maven/wrapper/maven-wrapper/3.2.0/maven-wrapper-3.2.0.jar' -OutFile '%WRAPPER_JAR%'"
)

REM Find Java
if defined JAVA_HOME (
    set JAVA_CMD=%JAVA_HOME%\bin\java.exe
) else (
    set JAVA_CMD=java
)

REM Run Maven
"%JAVA_CMD%" -classpath "%WRAPPER_JAR%" org.apache.maven.wrapper.MavenWrapperMain %*

endlocal
