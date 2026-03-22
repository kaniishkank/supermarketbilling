@echo off
cd /d C:\Users\Kaushikan\Desktop\SupermarketBilling

echo.
echo ================================
echo GitHub Push Script
echo ================================
echo.

set GITPATH=C:\Program Files\Git\cmd\git.exe

if not exist "%GITPATH%" (
    echo Git not found at: %GITPATH%
    exit /b 1
)

echo Configuring Git...
"%GITPATH%" config --global user.name "Kaushikan"
"%GITPATH%" config --global user.email "kaniishkank@gmail.com"

echo.
echo Initializing repository...
"%GITPATH%" init

echo.
echo Adding files...
"%GITPATH%" add .

echo.
echo Creating commit...
"%GITPATH%" commit -m "Initial commit: Complete Supermarket Billing System"

echo.
echo Adding remote...
"%GITPATH%" remote add origin "https://github.com/kaniishkank/supermarketbilling.git"

echo.
echo Renaming branch to main...
"%GITPATH%" branch -M main

echo.
echo Pushing to GitHub...
echo Please enter your GitHub credentials (username and personal access token) when prompted
"%GITPATH%" push -u origin main

echo.
echo GitHub push complete!
echo Visit: https://github.com/kaniishkank/supermarketbilling
echo.
pause
