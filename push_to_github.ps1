# PowerShell Script to Push to GitHub
# Run this after Git is installed

Write-Host "================================" -ForegroundColor Cyan
Write-Host "GitHub Push Automation Script" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

# Check if Git is installed
Write-Host "`nChecking for Git installation..." -ForegroundColor Yellow
$gitPath = git --version 2>$null
if ($null -eq $gitPath) {
    Write-Host "Git is not installed!" -ForegroundColor Red
    Write-Host "`nPlease install Git first:" -ForegroundColor Yellow
    Write-Host "  1. Download from https://git-scm.com/download/win" -ForegroundColor White
    Write-Host "  2. Or use: choco install git (if Chocolatey is installed)" -ForegroundColor White
    Write-Host "`nThen run this script again." -ForegroundColor Yellow
    exit
}
Write-Host "Git found: $gitPath" -ForegroundColor Green

# Configure Git
Write-Host "`n================================" -ForegroundColor Cyan
Write-Host "Git Configuration" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

$name = Read-Host "Enter your GitHub name (or press Enter to skip)"
if ($name) {
    git config --global user.name $name
    Write-Host "Name configured: $name" -ForegroundColor Green
}

$email = Read-Host "Enter your GitHub email (or press Enter to skip)"
if ($email) {
    git config --global user.email $email
    Write-Host "Email configured: $email" -ForegroundColor Green
}

# Initialize Repository
Write-Host "`n================================" -ForegroundColor Cyan
Write-Host "Initialize Repository" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

$currentDir = Get-Location
Write-Host "Current directory: $currentDir" -ForegroundColor White

if (Test-Path .git) {
    Write-Host "Git repository already initialized" -ForegroundColor Green
} else {
    Write-Host "Initializing git repository..." -ForegroundColor Yellow
    git init
    Write-Host "Repository initialized" -ForegroundColor Green
}

# Add files
Write-Host "`n================================" -ForegroundColor Cyan
Write-Host "Adding Files" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

Write-Host "Adding all files..." -ForegroundColor Yellow
git add .
Write-Host "Files added" -ForegroundColor Green

# Show status
Write-Host "`nRepository status:" -ForegroundColor Yellow
git status

# Commit
Write-Host "`n================================" -ForegroundColor Cyan
Write-Host "Create Commit" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

$commitMsg = Read-Host "Enter commit message (default: 'Initial commit: Supermarket Billing System')"
if (-not $commitMsg) {
    $commitMsg = "Initial commit: Complete Supermarket Billing System"
}

git commit -m $commitMsg
Write-Host "Commit created" -ForegroundColor Green

# Add remote
Write-Host "`n================================" -ForegroundColor Cyan
Write-Host "GitHub Repository" -ForegroundColor Cyan
Write-Host "================================" -ForegroundColor Cyan

Write-Host "`nSteps to create GitHub repository:" -ForegroundColor Yellow
Write-Host "  1. Go to https://github.com/new" -ForegroundColor White
Write-Host "  2. Repository name: SupermarketBilling" -ForegroundColor White
Write-Host "  3. Description: Complete Java console supermarket billing system" -ForegroundColor White
Write-Host "  4. Choose Public or Private" -ForegroundColor White
Write-Host "  5. DO NOT initialize with README" -ForegroundColor White
Write-Host "  6. Click Create Repository" -ForegroundColor White
Write-Host "  7. Copy the HTTPS URL" -ForegroundColor White

$repoUrl = Read-Host "`nEnter your GitHub repository URL"

if ($repoUrl) {
    Write-Host "Adding remote repository..." -ForegroundColor Yellow
    
    # Check if remote already exists
    $remoteExists = git remote get-url origin 2>$null
    if ($null -ne $remoteExists) {
        Write-Host "Removing existing remote..." -ForegroundColor Yellow
        git remote remove origin
    }
    
    git remote add origin $repoUrl
    Write-Host "Remote repository added" -ForegroundColor Green
    
    # Rename to main
    Write-Host "Renaming branch to main..." -ForegroundColor Yellow
    git branch -M main 2>$null
    
    # Push to GitHub
    Write-Host "`n================================" -ForegroundColor Cyan
    Write-Host "Pushing to GitHub" -ForegroundColor Cyan
    Write-Host "================================" -ForegroundColor Cyan
    
    Write-Host "Pushing files to GitHub..." -ForegroundColor Yellow
    Write-Host "If prompted, enter your GitHub credentials or Personal Access Token" -ForegroundColor Cyan
    
    git push -u origin main
    
    Write-Host "`nPush successful!" -ForegroundColor Green
    Write-Host "`nRepository URL: $repoUrl" -ForegroundColor Green
    
    # Verify
    Write-Host "`nVerify on GitHub:" -ForegroundColor Yellow
    $githubUrl = $repoUrl -replace '\.git$', ''
    Write-Host "Open: $githubUrl" -ForegroundColor Cyan
} else {
    Write-Host "No repository URL provided" -ForegroundColor Red
    Write-Host "Please run this script again and provide the GitHub repository URL" -ForegroundColor Yellow
}

Write-Host "`n================================" -ForegroundColor Cyan
Write-Host "Process Complete!" -ForegroundColor Green
Write-Host "================================" -ForegroundColor Cyan
