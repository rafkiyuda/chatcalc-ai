# PowerShell script to download all required JAR files
# Run this script: powershell -ExecutionPolicy Bypass -File download-libs.ps1

Write-Host "========================================" -ForegroundColor Green
Write-Host "Downloading Calculator Dependencies" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

# Create lib directory if it doesn't exist
if (-not (Test-Path "lib")) {
    New-Item -ItemType Directory -Force -Path "lib" | Out-Null
    Write-Host "Created lib directory" -ForegroundColor Yellow
}

# Define all required JARs
$libraries = @{
    "google-genai-1.0.0.jar" = "https://repo1.maven.org/maven2/com/google/genai/google-genai/1.0.0/google-genai-1.0.0.jar"
    "gson-2.10.1.jar" = "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar"
    "okhttp-4.12.0.jar" = "https://repo1.maven.org/maven2/com/squareup/okhttp3/okhttp/4.12.0/okhttp-4.12.0.jar"
    "okio-3.6.0.jar" = "https://repo1.maven.org/maven2/com/squareup/okio/okio/3.6.0/okio-3.6.0.jar"
    "kotlin-stdlib-1.9.20.jar" = "https://repo1.maven.org/maven2/org/jetbrains/kotlin/kotlin-stdlib/1.9.20/kotlin-stdlib-1.9.20.jar"
    "guava-32.1.3-jre.jar" = "https://repo1.maven.org/maven2/com/google/guava/guava/32.1.3-jre/guava-32.1.3-jre.jar"
    "httpclient-4.5.14.jar" = "https://repo1.maven.org/maven2/org/apache/httpcomponents/httpclient/4.5.14/httpclient-4.5.14.jar"
    "httpcore-4.4.16.jar" = "https://repo1.maven.org/maven2/org/apache/httpcomponents/httpcore/4.4.16/httpcore-4.4.16.jar"
    "jackson-databind-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-databind/2.15.2/jackson-databind-2.15.2.jar"
    "jackson-core-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-core/2.15.2/jackson-core-2.15.2.jar"
    "jackson-annotations-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-annotations/2.15.2/jackson-annotations-2.15.2.jar"
}

$downloadCount = 0
$skipCount = 0
$errorCount = 0

foreach ($jar in $libraries.Keys) {
    $outputPath = "lib\$jar"
    $url = $libraries[$jar]

    # Check if file already exists
    if (Test-Path $outputPath) {
        Write-Host "[SKIP] $jar (already exists)" -ForegroundColor Gray
        $skipCount++
        continue
    }

    try {
        Write-Host "[DOWNLOADING] $jar..." -ForegroundColor Cyan
        Invoke-WebRequest -Uri $url -OutFile $outputPath -ErrorAction Stop
        Write-Host "[SUCCESS] $jar downloaded" -ForegroundColor Green
        $downloadCount++
    }
    catch {
        Write-Host "[ERROR] Failed to download $jar" -ForegroundColor Red
        Write-Host "        Error: $($_.Exception.Message)" -ForegroundColor Red
        $errorCount++
    }
}

Write-Host ""
Write-Host "========================================" -ForegroundColor Green
Write-Host "Download Summary" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host "Downloaded: $downloadCount" -ForegroundColor Green
Write-Host "Skipped: $skipCount" -ForegroundColor Yellow
Write-Host "Errors: $errorCount" -ForegroundColor Red
Write-Host ""

if ($errorCount -eq 0) {
    Write-Host "All dependencies ready! You can now run the application." -ForegroundColor Green
    Write-Host ""
    Write-Host "Next steps:" -ForegroundColor Cyan
    Write-Host "1. Set your API key in src\com\calculator\constants\ApiConfig.java" -ForegroundColor White
    Write-Host "2. Run: run.bat" -ForegroundColor White
} else {
    Write-Host "Some downloads failed. Please check your internet connection." -ForegroundColor Red
}

Write-Host ""
Write-Host "Press any key to exit..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
