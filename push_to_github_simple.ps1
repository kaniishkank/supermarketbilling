# Simple Git push script
$gitExePaths = @(
    'C:\Program Files\Git\cmd\git.exe',
    'C:\Program Files (x86)\Git\cmd\git.exe',
    'C:\Git\cmd\git.exe'
)

$gitExe = $null
foreach ($path in $gitExePaths) {
    if (Test-Path $path) {
        $gitExe = $path
        Write-Host "Found Git at: $path" -ForegroundColor Green
        break
    }
}

if ($null -eq $gitExe) {
    Write-Host "Git not found in standard locations" -ForegroundColor Red
    exit 1
}

Write-Host "`nConfiguring Git..." -ForegroundColor Cyan
& $gitExe config --global user.name "Kaushikan"
& $gitExe config --global user.email "kaniishkank@gmail.com"

Write-Host "`nInitializing repository..." -ForegroundColor Cyan
& $gitExe init

Write-Host "`nAdding files..." -ForegroundColor Cyan
& $gitExe add .

Write-Host "`nCreating commit..." -ForegroundColor Cyan
& $gitExe commit -m "Initial commit: Complete Supermarket Billing System"

Write-Host "`nAdding remote..." -ForegroundColor Cyan
& $gitExe remote add origin "https://github.com/kaniishkank/supermarketbilling.git"

Write-Host "`nRenaming branch to main..." -ForegroundColor Cyan
& $gitExe branch -M main

Write-Host "`nPushing to GitHub..." -ForegroundColor Cyan
Write-Host "Please enter your GitHub credentials when prompted" -ForegroundColor Yellow
& $gitExe push -u origin main

Write-Host "`nGitHub push complete!" -ForegroundColor Green
Write-Host "Visit: https://github.com/kaniishkank/supermarketbilling" -ForegroundColor Cyan
