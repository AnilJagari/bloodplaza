# --- Donor Folder & File Creator Script ---
# Navigate to project root
Set-Location "C:\Users\WELCOME\Downloads\bloodplaza"

Write-Host "🚀 Creating Donor-related files and folders..."

# --- 1️⃣ Java package structure ---
$baseJavaPath = "src\main\java\com\bloodplaza\bloodplaza"

# Ensure base directories exist
New-Item -ItemType Directory -Force -Path "$baseJavaPath\controller\donor" | Out-Null
New-Item -ItemType Directory -Force -Path "$baseJavaPath\model" | Out-Null
New-Item -ItemType Directory -Force -Path "$baseJavaPath\repository" | Out-Null
New-Item -ItemType Directory -Force -Path "$baseJavaPath\service" | Out-Null

# --- Create Donor Java files ---
New-Item -ItemType File -Force -Path "$baseJavaPath\controller\donor\DonorController.java" | Out-Null
New-Item -ItemType File -Force -Path "$baseJavaPath\model\Donor.java" | Out-Null
New-Item -ItemType File -Force -Path "$baseJavaPath\repository\DonorRepository.java" | Out-Null
New-Item -ItemType File -Force -Path "$baseJavaPath\service\DonorService.java" | Out-Null
New-Item -ItemType File -Force -Path "$baseJavaPath\service\DonorServiceImpl.java" | Out-Null

Write-Host "✅ Donor-related Java files created successfully!"

# --- 2️⃣ Resources/templates structure ---
$resourcesPath = "src\main\resources\templates\donor"

# Create donor templates folder
New-Item -ItemType Directory -Force -Path $resourcesPath | Out-Null

# Create donor HTML files
New-Item -ItemType File -Force -Path "$resourcesPath\donor-login.html" | Out-Null
New-Item -ItemType File -Force -Path "$resourcesPath\donor-signup.html" | Out-Null
New-Item -ItemType File -Force -Path "$resourcesPath\donor-success.html" | Out-Null

Write-Host "✅ Donor-related HTML templates created successfully!"

# --- ✅ Done ---
Write-Host "🎉 All Donor-related folders and files created successfully!"
