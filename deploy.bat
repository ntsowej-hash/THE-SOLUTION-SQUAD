@echo off
REM Quick Deployment Script for Windows

echo ========================================
echo Smart Garden Planner - Deployment Script
echo ========================================
echo.

:menu
echo Select deployment option:
echo 1. Build JAR file
echo 2. Run JAR locally
echo 3. Build Docker image
echo 4. Run with Docker
echo 5. Run with Docker Compose
echo 6. Deploy to Heroku
echo 7. Exit
echo.

set /p choice="Enter your choice (1-7): "

if "%choice%"=="1" goto build_jar
if "%choice%"=="2" goto run_jar
if "%choice%"=="3" goto build_docker
if "%choice%"=="4" goto run_docker
if "%choice%"=="5" goto docker_compose
if "%choice%"=="6" goto heroku
if "%choice%"=="7" goto end
goto menu

:build_jar
echo.
echo Building JAR file...
call mvn clean package -DskipTests
echo.
echo JAR file created at: target\smart-garden-planner-1.0.0.jar
echo.
pause
goto menu

:run_jar
echo.
echo Running JAR file...
java -jar target\smart-garden-planner-1.0.0.jar
pause
goto menu

:build_docker
echo.
echo Building Docker image...
docker build -t garden-planner:1.0.0 .
echo.
echo Docker image built successfully!
echo.
pause
goto menu

:run_docker
echo.
echo Running Docker container...
docker run -p 8080:8080 garden-planner:1.0.0
pause
goto menu

:docker_compose
echo.
echo Starting with Docker Compose...
docker-compose up -d
echo.
echo Application started! Access at http://localhost:8080
echo.
echo To view logs: docker-compose logs -f
echo To stop: docker-compose down
echo.
pause
goto menu

:heroku
echo.
echo Deploying to Heroku...
echo.
set /p app_name="Enter Heroku app name: "
echo.
echo Creating Heroku app...
call heroku create %app_name%
echo.
echo Deploying...
git init
git add .
git commit -m "Deploy to Heroku"
call heroku git:remote -a %app_name%
git push heroku main
echo.
echo Opening app...
call heroku open
echo.
pause
goto menu

:end
echo.
echo Goodbye!
exit
