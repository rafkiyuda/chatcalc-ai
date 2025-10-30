# Complete dependency download script for google-genai-1.0.0
# This includes ALL transitive dependencies

Write-Host "========================================" -ForegroundColor Green
Write-Host "Downloading ALL Calculator Dependencies" -ForegroundColor Green
Write-Host "========================================" -ForegroundColor Green
Write-Host ""

if (-not (Test-Path "lib")) {
    New-Item -ItemType Directory -Force -Path "lib" | Out-Null
}

# Complete list of ALL required JARs (based on Maven Central dependency tree)
$libraries = @{
    # Main library
    "google-genai-1.0.0.jar" = "https://repo1.maven.org/maven2/com/google/genai/google-genai/1.0.0/google-genai-1.0.0.jar"

    # JSON libraries
    "gson-2.10.1.jar" = "https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar"

    # HTTP clients
    "okhttp-4.12.0.jar" = "https://repo1.maven.org/maven2/com/squareup/okhttp3/okhttp/4.12.0/okhttp-4.12.0.jar"
    "okio-3.6.0.jar" = "https://repo1.maven.org/maven2/com/squareup/okio/okio/3.6.0/okio-3.6.0.jar"
    "httpclient-4.5.14.jar" = "https://repo1.maven.org/maven2/org/apache/httpcomponents/httpclient/4.5.14/httpclient-4.5.14.jar"
    "httpcore-4.4.16.jar" = "https://repo1.maven.org/maven2/org/apache/httpcomponents/httpcore/4.4.16/httpcore-4.4.16.jar"

    # Kotlin
    "kotlin-stdlib-1.9.20.jar" = "https://repo1.maven.org/maven2/org/jetbrains/kotlin/kotlin-stdlib/1.9.20/kotlin-stdlib-1.9.20.jar"

    # Google libraries
    "guava-32.1.3-jre.jar" = "https://repo1.maven.org/maven2/com/google/guava/guava/32.1.3-jre/guava-32.1.3-jre.jar"
    "google-auth-library-oauth2-http-1.19.0.jar" = "https://repo1.maven.org/maven2/com/google/auth/google-auth-library-oauth2-http/1.19.0/google-auth-library-oauth2-http-1.19.0.jar"
    "google-auth-library-credentials-1.19.0.jar" = "https://repo1.maven.org/maven2/com/google/auth/google-auth-library-credentials/1.19.0/google-auth-library-credentials-1.19.0.jar"
    "api-common-2.15.0.jar" = "https://repo1.maven.org/maven2/com/google/api/api-common/2.15.0/api-common-2.15.0.jar"

    # Jackson (JSON processing)
    "jackson-databind-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-databind/2.15.2/jackson-databind-2.15.2.jar"
    "jackson-core-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-core/2.15.2/jackson-core-2.15.2.jar"
    "jackson-annotations-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/core/jackson-annotations/2.15.2/jackson-annotations-2.15.2.jar"
    "jackson-datatype-jdk8-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/datatype/jackson-datatype-jdk8/2.15.2/jackson-datatype-jdk8-2.15.2.jar"
    "jackson-datatype-jsr310-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/datatype/jackson-datatype-jsr310/2.15.2/jackson-datatype-jsr310-2.15.2.jar"
    "jackson-module-parameter-names-2.15.2.jar" = "https://repo1.maven.org/maven2/com/fasterxml/jackson/module/jackson-module-parameter-names/2.15.2/jackson-module-parameter-names-2.15.2.jar"

    # Other utilities
    "jspecify-1.0.0.jar" = "https://repo1.maven.org/maven2/org/jspecify/jspecify/1.0.0/jspecify-1.0.0.jar"
    "commons-logging-1.2.jar" = "https://repo1.maven.org/maven2/commons-logging/commons-logging/1.2/commons-logging-1.2.jar"
    "commons-codec-1.15.jar" = "https://repo1.maven.org/maven2/commons-codec/commons-codec/1.15/commons-codec-1.15.jar"
}

$downloadCount = 0
$skipCount = 0
$errorCount = 0

foreach ($jar in $libraries.Keys) {
    $outputPath = "lib\$jar"
    $url = $libraries[$jar]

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
    Write-Host "All dependencies ready!" -ForegroundColor Green
} else {
    Write-Host "Some downloads failed." -ForegroundColor Red
}

Write-Host ""
Write-Host "Press any key to exit..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")
