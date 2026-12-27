@rem
@rem Gradle startup script for Windows
@rem

@if "%DEBUG%"=="" @echo off
@rem ##########################################################################
@rem
@rem  Gradle startup script for Windows
@rem
@rem ##########################################################################

@rem Set local scope for the variables with windows NT shell
if "%OS%"=="Windows_NT" setlocal

@rem Add default JVM options here. You can also use JAVA_OPTS and GRADLE_OPTS to pass JVM options to this script.
set DEFAULT_JVM_OPTS=

set DIRNAME=%~dp0
if "%DIRNAME%"=="" set DIRNAME=.
set APP_BASE_NAME=%~n0
set APP_HOME=%DIRNAME%

@rem Resolve any "." and ".." in APP_HOME to make it shorter.
for %%i in ("%APP_HOME%") do set APP_HOME=%%~fi

@rem Define the Java command to use to start the JVM.
if not "%JAVA_HOME%"=="" goto useJavaHome
goto notFoundJava

:useJavaHome
set JAVACMD="%JAVA_HOME%\bin\java.exe"
if not exist "%JAVACMD%" goto notFoundJava

goto end

:notFoundJava
echo.
echo ERROR: JAVA_HOME is not defined correctly.
echo  We need JAVA_HOME to point to your JDK installation.
echo.
goto end

:end
@rem End of local scope.

rem If the user specified GRADLE_OPTS, add them to the command line.
if not "%GRADLE_OPTS%"=="" set GRADLE_OPTS_ARGS=%GRADLE_OPTS%

"%JAVACMD%" %DEFAULT_JVM_OPTS% %JAVA_OPTS% %GRADLE_OPTS_ARGS% "-Dorg.gradle.appname=%APP_BASE_NAME%" -classpath "%APP_HOME%\gradle\wrapper\gradle-wrapper.jar" org.gradle.wrapper.GradleWrapperMain %*

@rem End of script
