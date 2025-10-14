@echo off
echo ========================================
echo GitHub Push Script
echo ========================================
echo.

REM Check if git is installed
git --version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Git is not installed!
    echo.
    echo Please install Git from: https://git-scm.com/download/win
    echo After installation, restart this script.
    echo.
    pause
    exit /b 1
)

echo Git is installed. Proceeding...
echo.

REM Navigate to project directory
cd /d "%~dp0"

echo Step 1: Initializing Git repository...
git init
if %errorlevel% neq 0 (
    echo Git init failed or already initialized
)
echo.

echo Step 2: Adding all files...
git add .
if %errorlevel% neq 0 (
    echo Git add failed
    pause
    exit /b 1
)
echo.

echo Step 3: Creating commit...
git commit -m "first commit"
if %errorlevel% neq 0 (
    echo Git commit failed
    pause
    exit /b 1
)
echo.

echo Step 4: Setting main branch...
git branch -M main
if %errorlevel% neq 0 (
    echo Branch rename failed
)
echo.

echo Step 5: Adding remote repository...
git remote add origin https://github.com/ntsowej-hash/GeneralSmartGardern.git
if %errorlevel% neq 0 (
    echo Remote already exists or failed to add
    echo Trying to update remote...
    git remote set-url origin https://github.com/ntsowej-hash/GeneralSmartGardern.git
)
echo.

echo Step 6: Pushing to GitHub...
echo You may be asked for GitHub credentials...
echo Use your Personal Access Token as password!
echo.
git push -u origin main
if %errorlevel% neq 0 (
    echo.
    echo Push failed!
    echo.
    echo Common reasons:
    echo 1. Repository doesn't exist on GitHub
    echo 2. Authentication failed - use Personal Access Token
    echo 3. Network issues
    echo.
    echo See GIT_SETUP_AND_PUSH.md for help
    pause
    exit /b 1
)

echo.
echo ========================================
echo SUCCESS! Code pushed to GitHub!
echo ========================================
echo.
echo Repository: https://github.com/ntsowej-hash/GeneralSmartGardern
echo.
echo Next steps:
echo 1. Visit your repository on GitHub
echo 2. Deploy to Render using the repository
echo.
pause
