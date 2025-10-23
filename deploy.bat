@echo off
echo Deploying JSP-Servlet Multi-Language Product Management System...
echo.

REM Check if Tomcat is running
echo Checking Tomcat installation...
if not exist "%CATALINA_HOME%" (
    echo Error: CATALINA_HOME environment variable not set
    echo Please set CATALINA_HOME to your Tomcat installation directory
    pause
    exit /b 1
)

echo Tomcat found at: %CATALINA_HOME%

REM Copy application to webapps
echo Copying application to Tomcat webapps...
if exist "%CATALINA_HOME%\webapps\multilang-products" (
    echo Removing existing deployment...
    rmdir /s /q "%CATALINA_HOME%\webapps\multilang-products"
)

xcopy /E /I /Y "JSP-Servlet" "%CATALINA_HOME%\webapps\multilang-products"

echo.
echo ✅ Application deployed successfully!
echo.
echo Next steps:
echo 1. Make sure MySQL is running
echo 2. Run the database_setup.sql script
echo 3. Update database credentials in DatabaseConnection.java if needed
echo 4. Start Tomcat server
echo 5. Open browser and go to: http://localhost:8080/multilang-products
echo.
pause
